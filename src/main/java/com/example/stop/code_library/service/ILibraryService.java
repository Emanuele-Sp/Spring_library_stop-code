package com.example.stop.code_library.service;

import com.example.stop.code_library.model.dto.Book;

import java.util.List;

public interface ILibraryService {

    /**
     * Aggiungo un nuovo libro
     * @param book Libro aggiunto
     * @return
     */
    // CREATE un nuovo libro -> POST
    Book createBook(Book book);

    /**
     * Ritorna tutti i libri
     * @return Una lista di libri
     */
    // READ tutti i libri -> GET
    List<Book> getAllBooks();

    /**
     * Leggo un libro tramite il suo id
     * @param id L'id del libro
     * @return Il libro richiesto
     */
    // READ un libro secondo l'ID-> GET
    Book getBookById(short id);

    /**
     * Aggiorno il libro richiesto
     * @param id L'id del libro
     * @param updateBook I nuovi dati del libro da aggiornare
     * @return Il libro aggiornato
     */
    // UPDATE un libro tramite ID -> PUT
    Book updateBook(short id, Book updateBook);

    /**
     * Elimino il libro
     * @param id L'id del libro
     * @return TRUE se il libro è stato eliminato, altrimenti FALSE
     */
    // DELETE UN LIBRO TRAMITE ID -> DELETE
    Boolean deleteBook(short id);
}
