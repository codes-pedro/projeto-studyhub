package org.example.api.disciplina.repositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.example.api.disciplina.dominio.Disciplina;
import org.example.infra.database.Conexao;
import org.example.infra.exceptions.BancoDeDadosException;

/**
 * Repositório JDBC para persistência de disciplinas e suas duas notas de unidade.
 */
public class DisciplinaRepositorio {

    private static final String SELECT_COLS =
            "SELECT id_disciplina, nome_disciplina, nome_professor, nota_primeira_unidade, nota_segunda_unidade FROM disciplina";

    public Disciplina salvar(Disciplina disciplina) {
        String sql = "INSERT INTO disciplina (nome_disciplina, nome_professor, nota_primeira_unidade, nota_segunda_unidade) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, disciplina.getNomeDisciplina());
            stmt.setString(2, disciplina.getNomeProfessor());
            setNotaParam(stmt, 3, disciplina.getNotaPrimeiraUnidade());
            setNotaParam(stmt, 4, disciplina.getNotaSegundaUnidade());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    disciplina.setIdDisciplina(rs.getLong(1));
                }
            }
            return disciplina;
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao salvar disciplina", e);
        }
    }

    public Optional<Disciplina> buscarPorId(Long idDisciplina) {
        String sql = SELECT_COLS + " WHERE id_disciplina = ?";
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, idDisciplina);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapear(rs));
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao buscar disciplina por ID", e);
        }
    }

    public List<Disciplina> listarTodas() {
        String sql = SELECT_COLS + " ORDER BY nome_disciplina";
        List<Disciplina> lista = new ArrayList<>();
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
            return lista;
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao listar disciplinas", e);
        }
    }

    public List<Disciplina> buscarPorNomeOuProfessor(String termo) {
        String sql = SELECT_COLS + " WHERE LOWER(nome_disciplina) LIKE LOWER(?) OR LOWER(nome_professor) LIKE LOWER(?) ORDER BY nome_disciplina";
        List<Disciplina> lista = new ArrayList<>();
        String filtro = "%" + termo + "%";
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, filtro);
            stmt.setString(2, filtro);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
            return lista;
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao buscar disciplina por nome ou professor", e);
        }
    }

    public void atualizar(Disciplina disciplina) {
        String sql = "UPDATE disciplina SET nome_disciplina = ?, nome_professor = ?, nota_primeira_unidade = ?, nota_segunda_unidade = ? WHERE id_disciplina = ?";
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, disciplina.getNomeDisciplina());
            stmt.setString(2, disciplina.getNomeProfessor());
            setNotaParam(stmt, 3, disciplina.getNotaPrimeiraUnidade());
            setNotaParam(stmt, 4, disciplina.getNotaSegundaUnidade());
            stmt.setLong(5, disciplina.getIdDisciplina());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao atualizar disciplina", e);
        }
    }

    public void definirNotas(Long idDisciplina, Double notaPrimeiraUnidade, Double notaSegundaUnidade) {
        String sql = "UPDATE disciplina SET nota_primeira_unidade = ?, nota_segunda_unidade = ? WHERE id_disciplina = ?";
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            setNotaParam(stmt, 1, notaPrimeiraUnidade);
            setNotaParam(stmt, 2, notaSegundaUnidade);
            stmt.setLong(3, idDisciplina);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao atualizar notas da disciplina", e);
        }
    }

    public void deletar(Long idDisciplina) {
        String sql = "DELETE FROM disciplina WHERE id_disciplina = ?";
        try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, idDisciplina);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao deletar disciplina", e);
        }
    }

    private void setNotaParam(PreparedStatement stmt, int index, Double nota) throws SQLException {
        if (nota != null) {
            stmt.setDouble(index, nota);
        } else {
            stmt.setNull(index, Types.NUMERIC);
        }
    }

    private Disciplina mapear(ResultSet rs) throws SQLException {
        Double nota1 = rs.getObject("nota_primeira_unidade") != null ? rs.getDouble("nota_primeira_unidade") : null;
        Double nota2 = rs.getObject("nota_segunda_unidade") != null ? rs.getDouble("nota_segunda_unidade") : null;
        return new Disciplina(
                rs.getLong("id_disciplina"),
                rs.getString("nome_disciplina"),
                rs.getString("nome_professor"),
                nota1,
                nota2
        );
    }
}
