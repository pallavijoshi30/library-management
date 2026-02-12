package com.pallavi.libraryManagement.controller;

import com.pallavi.libraryManagement.dao.entity.BookIssue;
import com.pallavi.libraryManagement.dto.BookIssueTO;
import com.pallavi.libraryManagement.service.BookIssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/issues")
public class BookIssueController {
    @Autowired
    BookIssueService bookIssueService;

    @PostMapping
    public ResponseEntity<BookIssue> issueBook(@RequestBody BookIssueTO bookIssueTO){
        return ResponseEntity.ok(bookIssueService.issueBook(bookIssueTO));
    }
}
