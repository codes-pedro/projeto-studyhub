package org.example.infra.modulos.repositorio;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.example.infra.modulos.dto.AtividadeResponse;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


import org.example.infra.database.Conexao;
import org.example.infra.modulos.dto.AtividadeRequest;
import java.time.LocalDate;

public class AtividadeRepositorio {
	

public Long criarAtividade(AtividadeRequest req) throws SQLException {

    String sql = """
        INSERT INTO atividade (
            titulo,
            tipo,
            id_disciplina,
            prazo_entrega,
            prioridade
        )
        VALUES (?, ?, ?, ?, ?)
        RETURNING id_atividade
        """;

    try (Connection conexao = Conexao.getConnection();
         PreparedStatement stmt = conexao.prepareStatement(sql)) {

        stmt.setString(1, req.titulo());
        stmt.setString(2, req.tipo());
        if (req.idDisciplina() == null) {
            stmt.setNull(3, java.sql.Types.BIGINT);
        } else {
            stmt.setLong(3, req.idDisciplina());
        }
        if (req.dataEntrega() == null) {
            stmt.setNull(4, java.sql.Types.DATE);
        } else {
            stmt.setDate(4, java.sql.Date.valueOf(req.dataEntrega()));
        }
        stmt.setString(5, req.prioridade());

        try (ResultSet resultado = stmt.executeQuery()) {

            if (resultado.next()) {
                return resultado.getLong("id_atividade");
            }
        }
    }

    throw new SQLException("Não foi possível cadastrar a atividade.");
}


public List<AtividadeResponse> listarAtividades(Boolean status) throws SQLException {

    String sql = """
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
        WHERE (CAST(? AS BOOLEAN) IS NULL OR a.status = ?)
        ORDER BY a.prazo_entrega
        """;

    List<AtividadeResponse> atividades = new ArrayList<>();

    try (Connection conexao = Conexao.getConnection();
         PreparedStatement stmt = conexao.prepareStatement(sql)) {

        if (status == null) {
            stmt.setNull(1, java.sql.Types.BOOLEAN);
            stmt.setNull(2, java.sql.Types.BOOLEAN);
        } else {
            stmt.setBoolean(1, status);
            stmt.setBoolean(2, status);
        }

        try (ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {
            	
            	java.sql.Date prazo = resultado.getDate("prazo_entrega");

            	LocalDate dataEntrega = (prazo != null)
            	        ? prazo.toLocalDate()
            	        : null;

                Long idDisciplina = resultado.getObject("id_disciplina", Long.class);

                AtividadeResponse atividade = new AtividadeResponse(
                    resultado.getLong("id_atividade"),
                    resultado.getString("titulo"),
                    resultado.getString("tipo"),
                    resultado.getBoolean("status"),
                    idDisciplina,
                    resultado.getString("nome_disciplina"),
                    dataEntrega,
                    resultado.getString("prioridade")
                );

                atividades.add(atividade);
            }
        }
    }

    return atividades;
}

	public AtividadeResponse Buscarid(Long id) throws SQLException {
		String sql = """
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
		        WHERE a.id_atividade = ?
		        """;
		
		 try (Connection conexao = Conexao.getConnection();
		         PreparedStatement stmt = conexao.prepareStatement(sql)) {

		        stmt.setLong(1, id);

		        try (ResultSet resultado = stmt.executeQuery()) {
		        	
		        	 if (resultado.next()) {

		                 Long idDisciplina =
		                     resultado.getObject("id_disciplina", Long.class);
		                 
		                 java.sql.Date prazo = resultado.getDate("prazo_entrega");

		                 LocalDate dataEntrega = (prazo != null)
		                         ? prazo.toLocalDate()
		                         : null;

		                 return new AtividadeResponse(
		                     resultado.getLong("id_atividade"),
		                     resultado.getString("titulo"),
		                     resultado.getString("tipo"),
		                     resultado.getBoolean("status"),
		                     idDisciplina,
		                     resultado.getString("nome_disciplina"),
		                     dataEntrega,
		                     resultado.getString("prioridade")
		                 );
		        }
		
	}

}
		 return null;
	}
	
	public boolean alterarAtividade(Long id, AtividadeRequest req) throws SQLException {
		
		 String sql = """
			        UPDATE atividade
			        SET
			            titulo = ?,
			            tipo = ?,
			            id_disciplina = ?,
			            prazo_entrega = ?,
			            prioridade = ?
			        WHERE id_atividade = ?
			        """;
		 try (Connection conexao = Conexao.getConnection();
		         PreparedStatement stmt = conexao.prepareStatement(sql)) {
			 
			 stmt.setString(1, req.titulo());
		        stmt.setString(2, req.tipo());

		        if (req.idDisciplina() == null) {
		            stmt.setNull(3, java.sql.Types.BIGINT);
		        } else {
		            stmt.setLong(3, req.idDisciplina());
		        }
		        
		        if (req.dataEntrega() == null) {
		            stmt.setNull(4, java.sql.Types.DATE);
		        } else {
		            stmt.setDate(4, java.sql.Date.valueOf(req.dataEntrega()));
		        }
		        stmt.setString(5, req.prioridade());
		        stmt.setLong(6, id);
		        
		        return stmt.executeUpdate() > 0;

		 }	 
	}
	
	public boolean excluirAtividade(Long id) throws SQLException  {
		
		String sql = """
		        DELETE FROM atividade
		        WHERE id_atividade = ?
		        """;
		
		 try (Connection conexao = Conexao.getConnection();
		         PreparedStatement stmt = conexao.prepareStatement(sql)) {
			 
			 stmt.setLong(1, id);

		        return stmt.executeUpdate() > 0; 
		        
		 }
		
	}
}
	
	
	
		 
		