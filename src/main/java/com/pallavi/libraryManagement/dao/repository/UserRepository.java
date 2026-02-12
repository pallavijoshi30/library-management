package com.pallavi.libraryManagement.dao.repository;

import com.pallavi.libraryManagement.dao.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {
  List<User> findAllByName(String s);
}
