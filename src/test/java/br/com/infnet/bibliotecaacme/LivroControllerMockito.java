package br.com.infnet.bibliotecaacme;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class LivroControllerMockito {
    @Mock
    private BibliotecaService bibliotecaService;
    @InjectMocks //-> Classe q eu quero testar
    private LivroController livroController;
    @ParameterizedTest(name="Controller repassa o Id {0}")
    @CsvSource({"1, O Pequeno Príncipe", "2, Dom Casmurro"})
    public void deveRepassarOIdDoEmprestimo(long id, String titulo){
        Livro emprestado = new Livro(id, titulo, false);
        when(bibliotecaService.emprestar(id)).thenReturn(emprestado);

        Livro resultado = livroController.emprestar(id);
        assertEquals(emprestado,resultado);
        verify(bibliotecaService).emprestar(id);

    }

}
