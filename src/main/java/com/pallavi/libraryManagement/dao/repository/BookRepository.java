package com.pallavi.libraryManagement.dao.repository;

import com.pallavi.libraryManagement.dao.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Integer> {
    List<Book> findAllByName(String name);
    List<Book> findAllByAuthor(String author);
    boolean existsByNameAndAuthor(String name, String author);


}
