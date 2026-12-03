package br.com.infnet.bibliotecaacme;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.server.ResponseStatusException;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LivroController.class)
public class LivroControllerTest {
    @Autowired
    MockMvc mockMvc;
    @MockitoBean
    private BibliotecaService bibliotecaService;
    @MockitoBean
    private LivroService livroService;

    @Test
    void deveRetornar200EOLivroEmprestado() throws Exception {

        when(bibliotecaService
                .emprestar(1L))
                .thenReturn(new Livro(1L, "O Pequeno Príncipe", false));

        mockMvc
                .perform(post("/livros/{id}/emprestar",1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.titulo").value("O Pequeno Príncipe"))
                .andExpect(jsonPath("$.disponivel").value(false));
    }
    @Test
    void deveRetornar200EOLivroDevolvido() throws Exception {
        when(bibliotecaService
                .devolver(1L))
                .thenReturn(new Livro(1L, "O Pequeno Príncipe", true));
        mockMvc.perform(post("/livros/{id}/devolver",1L))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.titulo").value("O Pequeno Príncipe"))
                .andExpect(jsonPath("$.disponivel").value(true));
    }

    @ParameterizedTest(name="Emprestimo do Livro {0} retorna HTTP: {1}")
    @CsvSource({"99,404","1,409"})
    void deveREtornarOStatusDoErroDeEmprestimo(long id, int statusEsperado) throws Exception {
        when(bibliotecaService.emprestar(id))
                .thenThrow(new ResponseStatusException(HttpStatus.resolve(statusEsperado)));
        mockMvc.perform(post("/livros/{id}/emprestar",id))
                .andExpect(status().is(statusEsperado));

    }
}
