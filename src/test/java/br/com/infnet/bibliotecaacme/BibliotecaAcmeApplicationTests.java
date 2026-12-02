package br.com.infnet.bibliotecaacme;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BibliotecaAcmeApplicationTests {
    @Autowired
    BibliotecaService biblioteca;

    @Test
    void deveIniciarComDoisLivrosDisponiveis(){
        List<Livro> livros = biblioteca.listar();
        System.out.println(livros);
        assertTrue(livros.size() == 2);
        assertEquals(1L, livros.get(0).id());
        assertEquals(2L, livros.get(1).id());
        List<Long> ids = List.of(1L, 2L);
        //[1L,2L] ==
        List<Long> idsDosLivros = livros.stream().map(livro -> livro.id()).toList();
        System.out.println(idsDosLivros);
        assertEquals(ids,idsDosLivros);
        assertTrue(livros.get(0).disponivel());
        assertTrue(livros.get(1).disponivel());
        boolean todosDisponiveis = livros.stream().allMatch(livro -> livro.disponivel());
        assertTrue(todosDisponiveis);
        //
        //livros = [Livro[id=1, titulo=O Pequeno Príncipe, disponivel=true], Livro[id=2, titulo=Dom Casmurro, disponivel=true]]
        /*
            livros.stream.map(livros -> {livro.getId()}).toList()
            list ids = []
            for(Livro livro: livros){
                    ids.add(livro.get(i))
            }
            ids = [1,2]


         */
        //[1,2,3,4,5,6,7,8] = lista
        //map()
        /*
        lista = lista.stream.map(i -> {i * i}).toList()
         */
        //for(int i =0;i<lista.size();i++
        /*
        for(i=0;i<lista.size();i++
            lista[i] = lista[i] * lista[i]
         */

    }
    @Test
    @DisplayName("Deve atualizar o acervo ao emprestar um livro")
    @DirtiesContext
    void deveAtualizarOAcervo(){
        //Arrange
        Livro emprestado = biblioteca.emprestar(1L);
        assertEquals(1L, emprestado.id());
        assertFalse(emprestado.disponivel());
        assertTrue(biblioteca.listar().contains(emprestado));
    }
    @Test
    @DirtiesContext
    void deveImpedirUmEmprestimoDoMesmoLivro(){
        Livro emprestado = biblioteca.emprestar(1L);
        assertThrows(ResponseStatusException.class, () -> {
            biblioteca.emprestar(1L);
        });
    }
    @ParameterizedTest(name="Devolução do livro inexistente {0}")
    @ValueSource(longs = {99L, 100L,-1L,-50000L,0})
    void deveRejeitarDevolucaoDeLivroInexistente(long id){
        assertThrows(ResponseStatusException.class, () -> {
            biblioteca.devolver(id);
        });

    }


}
