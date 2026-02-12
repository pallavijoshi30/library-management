package com.pallavi.libraryManagement.service;

import com.pallavi.libraryManagement.dao.entity.Book;
import com.pallavi.libraryManagement.dao.entity.BookIssue;
import com.pallavi.libraryManagement.dao.entity.User;
import com.pallavi.libraryManagement.dao.repository.BookIssueRepository;
import com.pallavi.libraryManagement.dao.repository.BookRepository;
import com.pallavi.libraryManagement.dao.repository.UserRepository;
import com.pallavi.libraryManagement.dto.BookIssueTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class BookIssueService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookIssueRepository bookIssueRepository;

    @Transactional
    public BookIssue issueBook(BookIssueTO bookIssueTO){
        Book book = bookRepository.findById(bookIssueTO.getBookId())
                .orElseThrow(() -> new IllegalStateException("Book not found"));

        if(!book.isAvailable()){
            throw new IllegalStateException("Book already issued");
        }

        User user = userRepository.findById(bookIssueTO.getUserId())
                .orElseThrow(()-> new IllegalStateException("user not found"));

        book.setAvailable(false);
        bookRepository.save(book);

        BookIssue bookIssue = new BookIssue();
        bookIssue.setBook(book);
        bookIssue.setUser(user);
        bookIssue.setIssueDate(LocalDate.now());
        bookIssue.setDueDate(LocalDate.now().plusDays(30));

       return  bookIssueRepository.save(bookIssue);
    }
}
