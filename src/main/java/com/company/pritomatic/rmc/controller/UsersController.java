package com.company.pritomatic.rmc.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.company.pritomatic.rmc.entity.Users;
import com.company.pritomatic.rmc.service.UsersService;

@RestController
@RequestMapping("/users")
public class UsersController {

    private final UsersService usersService;

    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }


    @PostMapping
    public ResponseEntity<Users> addUser(@RequestBody Users user) {

        Users savedUser = usersService.addUser(user);

        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<List<Users>> getAllUsers() {

        List<Users> users = usersService.getAllUsers();

        return ResponseEntity.ok(users);
    }




    @GetMapping("/{id}")
    public ResponseEntity<Users> getUserById(@PathVariable Long id) {

        Users user = usersService.getUserById(id);

        return ResponseEntity.ok(user);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Users> updateUser(
            @PathVariable Long id,
            @RequestBody Users user) {

        Users updatedUser = usersService.updateUser(id, user);

        return ResponseEntity.ok(updatedUser);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {

        usersService.deleteUser(id);

        return ResponseEntity.ok("User deleted successfully");
    }

    // Get User Role By ID
    @GetMapping("/{id}/role")
    public ResponseEntity<String> getUserRoleById(@PathVariable Long id) {

        String role = usersService.getRoleByUserId(id);

        return ResponseEntity.ok(role);
    }

    // Get User Role By Username
    @GetMapping("/username/{username}/role")
    public ResponseEntity<String> getUserRoleByUsername(
            @PathVariable String username) {

        String role = usersService.getRoleByUsername(username);

        return ResponseEntity.ok(role);
    }
}