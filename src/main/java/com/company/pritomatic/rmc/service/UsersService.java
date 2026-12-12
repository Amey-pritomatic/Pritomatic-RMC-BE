
package com.company.pritomatic.rmc.service;

import java.security.SecureRandom;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.company.pritomatic.rmc.entity.Users;
import com.company.pritomatic.rmc.repository.UsersRepository;

@Service
public class UsersService {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    private static final SecureRandom RANDOM = new SecureRandom();

    private static final String CHARACTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ" +
                    "abcdefghijklmnopqrstuvwxyz" +
                    "0123456789" +
                    "!@#$%^&*()-_=+";

    public UsersService(
            UsersRepository usersRepository,
            PasswordEncoder passwordEncoder,
            EmailService emailService) {

        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    // Generate Secure Random Password
    private String generateRandomPassword(int length) {

        StringBuilder password = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            int index = RANDOM.nextInt(CHARACTERS.length());
            password.append(CHARACTERS.charAt(index));
        }

        return password.toString();
    }

    // Add User
    @Transactional
    public Users addUser(Users user) {

        String rawPassword = user.getPassword();

        // Generate password if request password is empty
        if (rawPassword == null || rawPassword.isBlank()) {
            rawPassword = generateRandomPassword(20);
        }

        // Store only BCrypt encoded password
        user.setPassword(passwordEncoder.encode(rawPassword));

        // Save user in database
        Users savedUser = usersRepository.save(user);

        // Send original password to user's email
        emailService.sendUserCredentials(
                savedUser.getEmail(),
                savedUser.getUsername(),
                rawPassword
        );

        return savedUser;
    }

    // Get All Users
    public List<Users> getAllUsers() {
        return usersRepository.findAll();
    }

    // Get User By ID
    public Users getUserById(Long id) {
        return usersRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found with ID: " + id));
    }

    // Update User
    public Users updateUser(Long id, Users updatedUser) {

        Users existingUser = getUserById(id);

        existingUser.setFname(updatedUser.getFname());
        existingUser.setLname(updatedUser.getLname());
        existingUser.setUsername(updatedUser.getUsername());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setMobileNumber(updatedUser.getMobileNumber());
        existingUser.setRole(updatedUser.getRole());

        if (updatedUser.getPassword() != null &&
                !updatedUser.getPassword().isBlank()) {

            existingUser.setPassword(
                    passwordEncoder.encode(updatedUser.getPassword())
            );
        }

        return usersRepository.save(existingUser);
    }

    // Delete User
    public void deleteUser(Long id) {
        Users existingUser = getUserById(id);
        usersRepository.delete(existingUser);
    }

    // Get Role By User ID
    public String getRoleByUserId(Long uid) {
        return usersRepository.findRoleByUid(uid)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found with ID: " + uid));
    }

    // Get Role By Username
    public String getRoleByUsername(String username) {
        return usersRepository.findRoleByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found with username: " + username));
    }
}
