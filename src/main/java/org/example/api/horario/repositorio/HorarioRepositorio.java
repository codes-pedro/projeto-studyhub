package org.example.api.horario.repositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.example.api.horario.dominio.Horario;
import org.example.infra.database.Conexao;
import org.example.infra.exceptions.BancoDeDadosException;

/**
 * Repositório JDBC para persistência de horários semanais vinculados às disciplinas.
 */
public class HorarioRepositorio {

    private static final String BASE_SELECT = """
            SELECT h.id_horario, h.id_disciplina, d.nome_disciplina, h.dia_semana, h.hora_inicio, h.hora_fim, h.observacao
            FROM horario h
            INNER JOIN disciplina d ON h.id_disciplina = d.id_disciplina
            """;

    public Horario salvar(Horario horario) {
        String sql = "INSERT INTO horario (id_disciplina, dia_semana, hora_inicio, hora_fim, observacao) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setLong(1, horario.getIdDisciplina());
            stmt.setString(2, horario.getDiaSemana());
            stmt.setTime(3, Time.valueOf(horario.getHoraInicio()));
            stmt.setTime(4, Time.valueOf(horario.getHoraFim()));
            setObservacao(stmt, 5, horario.getObservacao());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    horario.setIdHorario(rs.getLong(1));
                }
            }
            return buscarPorId(horario.getIdHorario()).orElse(horario);
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao salvar horário", e);
        }
    }

    public List<Horario> listarTodos() {
        String sql = BASE_SELECT + " ORDER BY h.dia_semana, h.hora_inicio";
        List<Horario> lista = new ArrayList<>();
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
            return lista;
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao listar horários", e);
        }
    }

    public List<Horario> listarPorDia(String diaSemana) {
        String sql = BASE_SELECT + " WHERE h.dia_semana = ? ORDER BY h.hora_inicio";
        List<Horario> lista = new ArrayList<>();
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, diaSemana);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
            return lista;
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao listar horários por dia", e);
        }
    }

    public Optional<Horario> buscarPorId(Long idHorario) {
        String sql = BASE_SELECT + " WHERE h.id_horario = ?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, idHorario);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapear(rs));
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao buscar horário por ID", e);
        }
    }

    public Horario atualizar(Horario horario) {
        String sql = "UPDATE horario SET id_disciplina = ?, dia_semana = ?, hora_inicio = ?, hora_fim = ?, observacao = ? WHERE id_horario = ?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, horario.getIdDisciplina());
            stmt.setString(2, horario.getDiaSemana());
            stmt.setTime(3, Time.valueOf(horario.getHoraInicio()));
            stmt.setTime(4, Time.valueOf(horario.getHoraFim()));
            setObservacao(stmt, 5, horario.getObservacao());
            stmt.setLong(6, horario.getIdHorario());
            stmt.executeUpdate();
            return buscarPorId(horario.getIdHorario()).orElse(horario);
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao atualizar horário", e);
        }
    }

    public void deletar(Long idHorario) {
        String sql = "DELETE FROM horario WHERE id_horario = ?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, idHorario);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new BancoDeDadosException("Erro ao deletar horário", e);
        }
    }

    private void setObservacao(PreparedStatement stmt, int idx, String obs) throws SQLException {
        if (obs != null && !obs.isBlank()) {
            stmt.setString(idx, obs.trim());
        } else {
            stmt.setNull(idx, Types.VARCHAR);
        }
    }

    private Horario mapear(ResultSet rs) throws SQLException {
        return new Horario(
                rs.getLong("id_horario"),
                rs.getLong("id_disciplina"),
                rs.getString("nome_disciplina"),
                rs.getString("dia_semana"),
                rs.getTime("hora_inicio").toLocalTime(),
                rs.getTime("hora_fim").toLocalTime(),
                rs.getString("observacao")
        );
    }
}
