package com.pallavi.libraryManagement.dao.repository;

import com.pallavi.libraryManagement.dao.entity.Book;
import com.pallavi.libraryManagement.dao.entity.BookIssue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookIssueRepository extends JpaRepository<BookIssue, Integer> {

}
