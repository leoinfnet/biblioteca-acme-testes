package br.com.infnet.bibliotecaacme;

import java.util.List;

public interface LivroRepository {
    List<Livro> listar();
    Livro buscar(long id);
}
