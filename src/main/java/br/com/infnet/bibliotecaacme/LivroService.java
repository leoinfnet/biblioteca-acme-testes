package br.com.infnet.bibliotecaacme;

import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class LivroService {
    private OpenLibraryService openLibraryService;
    public LivroService(OpenLibraryService openLibraryService) {
        this.openLibraryService = openLibraryService;
    }
    public String consultarPorIsbn(String isbn) {
        OpenLibraryService.LivroExterno livroExterno = openLibraryService.consultarPorIsbn(isbn);
        return livroExterno.titulo().toUpperCase();
    }

}
