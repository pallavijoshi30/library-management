package com.pallavi.libraryManagement.service;

import com.pallavi.libraryManagement.dao.entity.Book;
import com.pallavi.libraryManagement.dao.repository.BookRepository;
import com.pallavi.libraryManagement.dto.BookTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public Book addBook(BookTO newBook){
        Book bookEntity = new Book();
        bookEntity.setAuthor(newBook.getAuthorName());
        bookEntity.setName(newBook.getBookName());
        if(bookRepository.existsByNameAndAuthor(newBook.getBookName(), newBook.getAuthorName())){
            throw new IllegalStateException("book already exists");
        }
        return bookRepository.save(bookEntity);

    }

    public List<Book> getBookByName(String bookName){
        return bookRepository.findAllByName(bookName);
    }

    public List<Book> getBookByAuthor(String authorName){
        return bookRepository.findAllByName(authorName);
    }



}
