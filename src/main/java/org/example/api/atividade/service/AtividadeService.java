package org.example.infra.modulos.service;
import java.util.concurrent.atomic.AtomicLong;
import org.example.infra.modulos.dominio.Atividades;
import java.util.ArrayList;
import java.util.List;
import org.example.infra.modulos.dto.AtividadeRequest;
import org.example.infra.modulos.dto.AtividadeResponse;

public class AtividadeService {
	
	private final List<Atividades> atividades = new ArrayList<>();
	private final AtomicLong proximoId = new AtomicLong(1);
	
	public AtividadeResponse criarAtividade(AtividadeRequest req ) {
		// validação dos atributos das atividades
		if (req.titulo() == null || req.titulo().isBlank()) {
			throw new IllegalArgumentException("O titulo é obrigatorio");
		}
		if (req.tipo() == null || req.tipo().isBlank()) {
			throw new IllegalArgumentException("O tipo é obrigatorio");
		}
		if (req.idDisciplina() == null ) {
			throw new IllegalArgumentException("a disciplina é obrigatorio");
		}
		
		//continuação com métodos que precisam de informações do retorno do banco de dados, 
		return null;
	}
	
	public AtividadeResponse alterarAtividade(Long id, AtividadeRequest req) {
		
		if (id == null) {
			throw new IllegalArgumentException("A o id da atividade é obrigátorio");
		}
		if (req.titulo() == null || req.titulo().isBlank()) {
			throw new IllegalArgumentException("O titulo é obrigatorio");
	    }
		if (req.tipo() == null || req.tipo().isBlank()) {
			throw new IllegalArgumentException("O tipo é obrigatorio");
		}
		if (req.idDisciplina() == null ) {
			throw new IllegalArgumentException("a disciplina é obrigatorio");
		}
		//continuação com métodos que precisam de informações do retorno do banco de dados, 
		return null;
	}
	
	public void excluirAtividade(Long id) {
		
		if (id == null) {
			throw new IllegalArgumentException("o id da atividade é obrigatorio");	
		}
	}
	
	public List<AtividadeResponse> listarAtividades(Boolean status) {
		return null;
		
	}
	
	//continuação com métodos que precisam de informações do retorno do banco de dados, 	
		
	}


	
	
	
	
	
	
	
