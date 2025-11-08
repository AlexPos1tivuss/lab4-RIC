
package com.example.controller;

import com.example.entity.User;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/rest")
public class UserController {

    @Autowired
    private UserService userService;

    // Single user operations
    @PostMapping("/user/0")
    public ResponseEntity<?> createUser(@Valid @RequestBody User user, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body("Ошибка валидации: " + result.getAllErrors());
        }
        try {
            User createdUser = userService.createUser(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Ошибка создания пользователя: " + e.getMessage());
        }
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body("Некорректный ID пользователя");
        }
        
        Optional<User> user = userService.getUserById(id);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/user/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @Valid @RequestBody User userDetails, BindingResult result) {
        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body("Некорректный ID пользователя");
        }
        
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body("Ошибка валидации: " + result.getAllErrors());
        }
        
        try {
            User updatedUser = userService.updateUser(id, userDetails);
            return ResponseEntity.ok(updatedUser);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Ошибка обновления пользователя: " + e.getMessage());
        }
    }

    @DeleteMapping("/user/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body("Некорректный ID пользователя");
        }
        
        try {
            userService.deleteUser(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Multiple users operations
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @PostMapping("/users")
    public ResponseEntity<?> createMultipleUsers(@Valid @RequestBody List<User> users, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body("Ошибка валидации: " + result.getAllErrors());
        }
        
        if (users == null || users.isEmpty()) {
            return ResponseEntity.badRequest().body("Список пользователей не может быть пустым");
        }
        
        try {
            List<User> createdUsers = userService.createMultipleUsers(users);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdUsers);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Ошибка создания пользователей: " + e.getMessage());
        }
    }

    @PutMapping("/users")
    public ResponseEntity<?> updateMultipleUsers(@Valid @RequestBody List<User> users, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body("Ошибка валидации: " + result.getAllErrors());
        }
        
        if (users == null || users.isEmpty()) {
            return ResponseEntity.badRequest().body("Список пользователей не может быть пустым");
        }
        
        try {
            List<User> updatedUsers = userService.createMultipleUsers(users);
            return ResponseEntity.ok(updatedUsers);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Ошибка обновления пользователей: " + e.getMessage());
        }
    }

    @DeleteMapping("/users")
    public ResponseEntity<?> deleteAllUsers() {
        try {
            userService.deleteAllUsers();
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Ошибка удаления пользователей: " + e.getMessage());
        }
    }
}
