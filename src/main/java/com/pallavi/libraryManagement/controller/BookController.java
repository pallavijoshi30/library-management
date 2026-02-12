package com.pallavi.libraryManagement.controller;

import com.pallavi.libraryManagement.dto.BookTO;
import com.pallavi.libraryManagement.dao.entity.Book;
import com.pallavi.libraryManagement.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping("/save")
    public ResponseEntity<Book> addBook(@RequestBody BookTO bookTO){
        return new ResponseEntity<>(bookService.addBook(bookTO), HttpStatus.CREATED);
    }

    @GetMapping("/get/{author}")
    public ResponseEntity<List<Book>> getBookByAuthor(@PathVariable String author){
        return new ResponseEntity<>(bookService.getBookByAuthor(author), HttpStatus.FOUND);
    }
}
