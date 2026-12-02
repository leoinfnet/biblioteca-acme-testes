package br.com.infnet.bibliotecaacme;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/isbn")
public class CatalogoExternoController {

	private final LivroService livroService;

	public CatalogoExternoController( LivroService livroService) {
        this.livroService = livroService;
    }

	@GetMapping("/{isbn}")
	public ResponseEntity consultarPorIsbn(@PathVariable("isbn") String isbn) {
		String titulo = livroService.consultarPorIsbn(isbn);
		return ResponseEntity.ok().body(Map.of("titulo", titulo));
	}
}
