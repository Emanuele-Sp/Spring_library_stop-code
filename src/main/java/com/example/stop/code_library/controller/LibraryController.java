package com.example.stop.code_library.controller;

import com.example.stop.code_library.model.dto.Book;
import com.example.stop.code_library.service.ILibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class LibraryController {

    private final ILibraryService libraryService;

    @Autowired
    public LibraryController(ILibraryService libraryService){
        this.libraryService = libraryService;
    }

    @GetMapping
    public List<Book> getAllBooks(){
        return libraryService.getAllBooks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable short id){
        Book book = libraryService.getBookById(id);
        if (book == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(book);
    }

    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book){
        Book createBook = libraryService.createBook(book);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable short id,
            @RequestBody Book updateBook){
       Book book = libraryService.updateBook(id,updateBook);
       if (book == null) ResponseEntity.notFound().build();
       return ResponseEntity.ok(updateBook);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Book> deleteBook(@PathVariable short id){
        Boolean deleteBook = libraryService.deleteBook(id);
        if (deleteBook) return ResponseEntity.ok().build();
        return ResponseEntity.notFound().build();
    }
}
