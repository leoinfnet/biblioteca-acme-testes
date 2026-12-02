package br.com.infnet.bibliotecaacme;

import java.util.List;
import java.util.Locale;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

@Service
public class OpenLibraryService {

	private final RestClient cliente;

	public OpenLibraryService(@Value("${open-library.base-url:https://openlibrary.org}") String baseUrl) {
		var fabrica = new SimpleClientHttpRequestFactory();
		fabrica.setConnectTimeout(3000);
		fabrica.setReadTimeout(5000);
		this.cliente = RestClient.builder()
				.baseUrl(baseUrl)
				.requestFactory(fabrica)
				.defaultHeader(HttpHeaders.USER_AGENT, "BibliotecaACME/1.0")
				.build();
	}

	public LivroExterno consultarPorIsbn(String valor) {
		String isbn = valor.replace("-", "").toUpperCase(Locale.ROOT);
		if (!isbn.matches("[0-9]{9}[0-9X]|97[89][0-9]{10}")) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Formato de ISBN inválido");
		}

		ResultadoBusca resultado;
		try {
			resultado = cliente.get()
					.uri(uri -> uri.path("/search.json")
							.queryParam("q", "isbn:" + isbn)
							.queryParam("fields", "title,author_name")
							.queryParam("limit", 1)
							.build())
					.accept(MediaType.APPLICATION_JSON)
					.retrieve()
					.body(ResultadoBusca.class);
		} catch (RestClientException erro) {
			throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Falha na consulta à Open Library", erro);
		}

		if (resultado == null || resultado.docs() == null) {
			throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Resposta inválida da Open Library");
		}
		if (resultado.docs().isEmpty()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "ISBN não encontrado na Open Library");
		}

		Documento livro = resultado.docs().getFirst();
		if (livro == null || livro.title() == null || livro.title().isBlank()) {
			throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Resposta inválida da Open Library");
		}
		List<String> autores = livro.autores() == null ? List.of() : livro.autores();
		return new LivroExterno(isbn, livro.title(), autores);
	}

	private record ResultadoBusca(List<Documento> docs) {
	}

	private record Documento(String title, @JsonProperty("author_name") List<String> autores) {
	}

	public record LivroExterno(String isbn, String titulo, List<String> autores) {
	}
}
