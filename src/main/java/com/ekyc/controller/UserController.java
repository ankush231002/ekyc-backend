package com.ekyc.controller;

import com.ekyc.dto.UserDto;
import com.ekyc.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {


    //constructor injection
    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }



    // GET /api/users  -> list all users
    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<UserDto> users = userService.getAllUsers();
        return ResponseEntity.ok(users);  // 200 OK
    }

    // GET /api/users/{id}  -> get one user
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable String id) {
        UserDto user = userService.getUserById(id);
        return ResponseEntity.ok(user);   // 200 OK
    }

    // POST /api/users  -> create user (no password yet, just for testing)
    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto dto) {
        UserDto created = userService.createUser(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);  // 201 CREATED
    }
}
