package org.example.api.atividade.repositorio;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.example.api.atividade.dominio.Atividades;
import org.example.infra.database.Conexao;
import org.example.infra.exceptions.BancoDeDadosException;

/**
 * Repositório JDBC para persistência de atividades usando a entidade de domínio.
 */
public class AtividadeRepositorio {

    private static final String BASE_SELECT = """
            SELECT
                a.id_atividade,
                a.titulo,
                a.tipo,
                a.status,
                a.id_disciplina,
                d.nome_disciplina,
                a.prazo_entrega,
                a.prioridade
            FROM atividade a
            LEFT JOIN disciplina d
                ON a.id_disciplina = d.id_disciplina
            """;

    public Atividades criarAtividade(Atividades atividade) {
        String sql = """
                INSERT INTO atividade (titulo, tipo, id_disciplina, prazo_entrega, prioridade)
                VALUES (?, ?, ?, ?, ?)
                RETURNING id_atividade
                """;
        try (Connection conexao = Conexao.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, atividade.getTitulo());
            stmt.setString(2, atividade.getTipo());
            if (atividade.getIdDisciplina() == null) {
                stmt.setNull(3, Types.BIGINT);
            } else {
                stmt.setLong(3, atividade.getIdDisciplina());
            }
            if (atividade.getDataEntrega() == null) {
                stmt.setNull(4, Types.DATE);
            } else {
                stmt.setDate(4, Date.valueOf(atividade.getDataEntrega()));
            }
            if (atividade.getPrioridade() == null || atividade.getPrioridade().isBlank()) {
                stmt.setNull(5, Types.VARCHAR);
            } else {
                stmt.setString(5, atividade.getPrioridade());
            }

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    long idGerado = rs.getLong("id_atividade");
                    return buscarPorId(idGerado).orElse(atividade);
                }
            }
            throw new BancoDeDadosException("Não foi possível cadastrar a atividade.", null);
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao cadastrar atividade", e);
        }
    }

    public List<Atividades> listarAtividades(Boolean status) {
        String sql = status == null
                ? BASE_SELECT + " ORDER BY a.prazo_entrega NULLS LAST, a.id_atividade DESC"
                : BASE_SELECT + " WHERE a.status = ? ORDER BY a.prazo_entrega NULLS LAST, a.id_atividade DESC";

        List<Atividades> atividades = new ArrayList<>();
        try (Connection conexao = Conexao.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            if (status != null) {
                stmt.setBoolean(1, status);
            }
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    atividades.add(mapear(rs));
                }
            }
            return atividades;
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao listar atividades", e);
        }
    }

    public Optional<Atividades> buscarPorId(Long id) {
        String sql = BASE_SELECT + " WHERE a.id_atividade = ?";
        try (Connection conexao = Conexao.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapear(rs));
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao buscar atividade por ID", e);
        }
    }

    public Atividades alterarAtividade(Atividades atividade) {
        String sql = """
                UPDATE atividade
                SET titulo = ?, tipo = ?, id_disciplina = ?, prazo_entrega = ?, prioridade = ?
                WHERE id_atividade = ?
                """;
        try (Connection conexao = Conexao.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, atividade.getTitulo());
            stmt.setString(2, atividade.getTipo());
            if (atividade.getIdDisciplina() == null) {
                stmt.setNull(3, Types.BIGINT);
            } else {
                stmt.setLong(3, atividade.getIdDisciplina());
            }
            if (atividade.getDataEntrega() == null) {
                stmt.setNull(4, Types.DATE);
            } else {
                stmt.setDate(4, Date.valueOf(atividade.getDataEntrega()));
            }
            if (atividade.getPrioridade() == null || atividade.getPrioridade().isBlank()) {
                stmt.setNull(5, Types.VARCHAR);
            } else {
                stmt.setString(5, atividade.getPrioridade());
            }
            stmt.setLong(6, atividade.getId());
            stmt.executeUpdate();
            return buscarPorId(atividade.getId()).orElse(atividade);
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao atualizar atividade", e);
        }
    }

    public Atividades alterarStatus(Long id, boolean status) {
        String sql = "UPDATE atividade SET status = ? WHERE id_atividade = ?";
        try (Connection conexao = Conexao.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setBoolean(1, status);
            stmt.setLong(2, id);
            stmt.executeUpdate();
            return buscarPorId(id).orElse(null);
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao atualizar status da atividade", e);
        }
    }

    public boolean excluirAtividade(Long id) {
        String sql = "DELETE FROM atividade WHERE id_atividade = ?";
        try (Connection conexao = Conexao.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setLong(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao excluir atividade", e);
        }
    }

    private Atividades mapear(ResultSet rs) throws SQLException {
        Date prazo = rs.getDate("prazo_entrega");
        LocalDate dataEntrega = prazo != null ? prazo.toLocalDate() : null;
        Long idDisciplina = rs.getObject("id_disciplina", Long.class);
        return new Atividades(
                rs.getLong("id_atividade"),
                rs.getString("titulo"),
                rs.getString("tipo"),
                rs.getBoolean("status"),
                idDisciplina,
                rs.getString("nome_disciplina"),
                dataEntrega,
                rs.getString("prioridade")
        );
    }
}
