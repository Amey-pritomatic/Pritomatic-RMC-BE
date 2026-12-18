package com.company.pritomatic.rmc.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.company.pritomatic.rmc.dto.ChangePasswordRequest;
import com.company.pritomatic.rmc.dto.ForgotPasswordRequest;
import com.company.pritomatic.rmc.dto.LoginRequest;
import com.company.pritomatic.rmc.dto.LoginResponse;
import com.company.pritomatic.rmc.dto.UpdateProfileRequest;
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


    // Update Profile - fname, lname, phone, email and password
    @PutMapping("/{id}/profile")
    public ResponseEntity<Users> updateProfile(
            @PathVariable Long id,
            @RequestBody UpdateProfileRequest profileRequest) {

        Users updatedUser = usersService.updateProfile(id, profileRequest);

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

    // Login - checks username or email, and password
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {

        LoginResponse loginResponse = usersService.login(
                loginRequest.getUsernameOrEmail(),
                loginRequest.getPassword());

        return ResponseEntity.ok(loginResponse);
    }

    // Change Password - verifies old password before setting the new one
    @PostMapping("/change-password")
    public ResponseEntity<String> changePassword(
            @RequestBody ChangePasswordRequest changePasswordRequest) {

        usersService.changePassword(
                changePasswordRequest.getUsernameOrEmail(),
                changePasswordRequest.getOldPassword(),
                changePasswordRequest.getNewPassword());

        return ResponseEntity.ok("Password changed successfully");
    }

    // Forgot Password - uses the given password if provided, otherwise
    // generates a random one and emails it to the user
    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(
            @RequestBody ForgotPasswordRequest forgotPasswordRequest) {

        boolean generated = usersService.forgotPassword(
                forgotPasswordRequest.getUsernameOrEmail(),
                forgotPasswordRequest.getNewPassword());

        String message = generated
                ? "A new password has been sent to the registered email"
                : "Password has been reset successfully";

        return ResponseEntity.ok(message);
    }
}