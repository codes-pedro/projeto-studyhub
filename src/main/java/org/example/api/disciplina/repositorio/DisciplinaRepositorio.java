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
import org.example.infra.database.Conexao;
import org.example.infra.exceptions.BancoDeDadosException;
import org.example.api.disciplina.dominio.Disciplina;

// Classe responsavel por acessar o banco de dados das disciplinas
public class DisciplinaRepositorio {

	public Disciplina salvar(Disciplina disciplina) {
		String sql = "INSERT INTO disciplina (nome, nome_professor, nota) VALUES (?, ?, ?)";
		try (Connection conn = Conexao.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			stmt.setString(1, disciplina.getNomeDisciplina());
			if (disciplina.getNomeProfessor() != null && !disciplina.getNomeProfessor().isBlank()) {
				stmt.setString(2, disciplina.getNomeProfessor());
			} else {
				stmt.setNull(2, Types.VARCHAR);
			}
			if (disciplina.getNota() != null) {
				stmt.setDouble(3, disciplina.getNota());
			} else {
				stmt.setNull(3, Types.DOUBLE);
			}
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
		String sql = "SELECT id_disciplina, nome, nome_professor, nota FROM disciplina WHERE id_disciplina = ?";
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
		String sql = "SELECT id_disciplina, nome, nome_professor, nota FROM disciplina ORDER BY nome";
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

	public List<Disciplina> buscarPorNome(String nomeDisciplina) {
		String sql = "SELECT id_disciplina, nome, nome_professor, nota FROM disciplina WHERE LOWER(nome) LIKE LOWER(?) ORDER BY nome";
		List<Disciplina> lista = new ArrayList<>();
		try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, "%" + nomeDisciplina + "%");
			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					lista.add(mapear(rs));
				}
			}
			return lista;
		} catch (SQLException e) {
			throw new BancoDeDadosException("Erro ao buscar disciplina por nome", e);
		}
	}

	public void atualizar(Disciplina disciplina) {
		String sql = "UPDATE disciplina SET nome = ?, nome_professor = ?, nota = ? WHERE id_disciplina = ?";
		try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, disciplina.getNomeDisciplina());
			if (disciplina.getNomeProfessor() != null && !disciplina.getNomeProfessor().isBlank()) {
				stmt.setString(2, disciplina.getNomeProfessor());
			} else {
				stmt.setNull(2, Types.VARCHAR);
			}
			if (disciplina.getNota() != null) {
				stmt.setDouble(3, disciplina.getNota());
			} else {
				stmt.setNull(3, Types.DOUBLE);
			}
			stmt.setLong(4, disciplina.getIdDisciplina());
			stmt.executeUpdate();
		} catch (SQLException e) {
			throw new BancoDeDadosException("Erro ao atualizar disciplina", e);
		}
	}

	public void definirNota(Long idDisciplina, Double nota) {
		String sql = "UPDATE disciplina SET nota = ? WHERE id_disciplina = ?";
		try (Connection conn = Conexao.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			if (nota != null) {
				stmt.setDouble(1, nota);
			} else {
				stmt.setNull(1, Types.DOUBLE);
			}
			stmt.setLong(2, idDisciplina);
			stmt.executeUpdate();
		} catch (SQLException e) {
			throw new BancoDeDadosException("Erro ao atualizar nota da disciplina", e);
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

	private Disciplina mapear(ResultSet rs) throws SQLException {
		Double nota = rs.getObject("nota") != null ? rs.getDouble("nota") : null;
		return new Disciplina(rs.getLong("id_disciplina"), rs.getString("nome"), rs.getString("nome_professor"), nota);
	}
}
