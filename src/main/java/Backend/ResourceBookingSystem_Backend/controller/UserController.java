package Backend.ResourceBookingSystem_Backend.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import Backend.ResourceBookingSystem_Backend.model.Users;
import Backend.ResourceBookingSystem_Backend.service.UserService;

@RestController
@RequestMapping("/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    UserService service;

    // =========================
    // GET ALL USERS
    // =========================
    @GetMapping
    public ResponseEntity<List<Users>> getAllUsers() {

        List<Users> users =
                service.getAllUsers();

        return ResponseEntity.ok(users);
    }

    // =========================
    // SAVE USER
    // =========================
    @PostMapping
    public ResponseEntity<Users> saveUser(
            @RequestBody Users user) {

        Users savedUser =
                service.saveUser(user);

        return ResponseEntity.ok(savedUser);
    }

    // =========================
    // GET USER BY ID
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>>
    getUserById(@PathVariable Long id) {

        Map<String, Object> response =
                service.getUserById(id);

        Integer code =
                (Integer) response.get("code");

        return ResponseEntity
                .status(code)
                .body(response);
    }

    // =========================
    // DELETE USER
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>>
    deleteUser(@PathVariable Long id) {

        Map<String, Object> response =
                service.deleteUser(id);

        Integer code =
                (Integer) response.get("code");

        return ResponseEntity
                .status(code)
                .body(response);
    }
}