package br.com.infnet.bibliotecaacme;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LivroServiceTest {
    @InjectMocks
    private LivroService livroService;
    @Mock
    private OpenLibraryService openLibraryService;

    @Test
    public void deveTransformarEmMaiusculo() {
        //Quando ->  openLibraryService.consultarPorIsbn(9780140328721) for chamado , entregue uma implementacão falsa!
        //Qual?
        //essa -> livroExterno
        //Arrange
        OpenLibraryService.LivroExterno livroExterno = new OpenLibraryService.LivroExterno("9780140328721",
                "DevoRadores De EStrelas", List.of("Leo Gloria"));
        when(openLibraryService.consultarPorIsbn("9780140328721")).thenReturn(livroExterno);
        //Act
        String resposta = livroService.consultarPorIsbn("9780140328721");
        //Assert
        assertEquals("DevoRadores De EStrelas".toUpperCase(), resposta);
        verify(openLibraryService).consultarPorIsbn("9780140328721");
        verify(openLibraryService,times(1)).consultarPorIsbn("9780140328721"); // Se fopi chamado exatamente 1 vez!
        verify(openLibraryService,never()).consultarPorIsbn("9780140328721"); // Não foi chamado nenhuma vez!
        verify(openLibraryService,atLeastOnce()).consultarPorIsbn("9780140328721"); // pelo menos uma vez
        verify(openLibraryService,atMost(2)).consultarPorIsbn("9780140328721"); // No maxima duas!



    }

}
