package com.example.stop.code_library.service;

import com.example.stop.code_library.model.dto.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibraryServiceImpl implements ILibraryService{

    // Memorizzo i libri
    private final List<Book> books = new ArrayList<>();

    @Override
    public Book createBook(Book book) {
        books.add(book);
        return book;
    }

    @Override
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    @Override
    public Book getBookById(short id) {
        for (Book b : books)
            if (b.getId() == id)
                return b;
        return null;
    }

    @Override
    public Book updateBook(short id, Book updateBook) {
        for (int i = 0; i < books.size(); i++){
            if (books.get(i).getId() == id){
                books.set(i, updateBook);
                return updateBook;
            }
        }
        return null;
    }

    @Override
    public Boolean deleteBook(short id) {
        return books.removeIf(book -> book.getId() == id);
    }
}
