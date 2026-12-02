package br.com.infnet.bibliotecaacme;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BibliotecaService {

	private final Map<Long, Livro> livros = new LinkedHashMap<>();
	public BibliotecaService() {
		livros.put(1L, new Livro(1, "O Pequeno Príncipe", true));
		livros.put(2L, new Livro(2, "Dom Casmurro", true));
	}

	public synchronized List<Livro> listar() {
		return List.copyOf(livros.values());
	}

	public synchronized Livro emprestar(long id) {
		Livro livro = buscar(id);
		if (!livro.disponivel()) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "O livro já está emprestado");
		}
		return atualizarDisponibilidade(livro, false);
	}

	public synchronized Livro devolver(long id) {
		Livro livro = buscar(id);
		if (livro.disponivel()) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "O livro não está emprestado");
		}
		return atualizarDisponibilidade(livro, true);
	}

	private Livro buscar(long id) {
		Livro livro = livros.get(id);
		if (livro == null) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Livro não encontrado");
		}
		return livro;
	}

	private Livro atualizarDisponibilidade(Livro livro, boolean disponivel) {
		Livro atualizado = new Livro(livro.id() , livro.titulo(), disponivel);
		livros.put(atualizado.id(), atualizado);
		return atualizado;
	}
}
