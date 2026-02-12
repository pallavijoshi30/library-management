package com.pallavi.libraryManagement.dao.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity

public class BookIssue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer issueId;

    @ManyToOne
    private Book book;

    @ManyToOne
    private User user;
    private LocalDate issueDate;
    private LocalDate returnDate;
    private LocalDate dueDate;
}
