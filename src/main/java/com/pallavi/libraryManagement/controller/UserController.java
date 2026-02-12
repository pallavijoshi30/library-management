package com.pallavi.libraryManagement.controller;

import com.pallavi.libraryManagement.dao.entity.User;
import com.pallavi.libraryManagement.dto.UserTO;
import com.pallavi.libraryManagement.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/save")
    public ResponseEntity<String> addUser(@Valid @RequestBody UserTO userTO){
        userService.addNewUser(userTO);
        return new ResponseEntity<>("saved", HttpStatus.CREATED);
    }

    @GetMapping("/get/{name}")
    public ResponseEntity<List<User>> getBookByAuthor(@Valid @PathVariable String name){
        return new ResponseEntity<>(userService.getUserByName(name), HttpStatus.FOUND);
    }
}
