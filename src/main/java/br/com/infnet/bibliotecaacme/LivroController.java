package br.com.infnet.bibliotecaacme;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/livros")
public class LivroController {

	private final BibliotecaService biblioteca;
	private final LivroService livroService;

	public LivroController(BibliotecaService biblioteca, LivroService livroService) {
		this.biblioteca = biblioteca;
        this.livroService = livroService;
    }

	@GetMapping
	public List<Livro> listar() {
		return biblioteca.listar();
	}

	@PostMapping("/{id}/emprestar")
	public Livro emprestar(@PathVariable("id") long id) {
		return biblioteca.emprestar(id );
	}

	@PostMapping("/{id}/devolver")
	public Livro devolver(@PathVariable("id") long id) {
		return biblioteca.devolver(id);
	}
}
