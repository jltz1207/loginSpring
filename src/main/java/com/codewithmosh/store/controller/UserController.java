package com.codewithmosh.store.controller;

import com.codewithmosh.store.model.User;
import com.codewithmosh.store.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;


    public UserController(UserService userService ){
        this.userService = userService;
    }

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> getAllUsers(){
        List<User> users = this.userService.getAllUsers();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of(
                        "success", true,
                        "message", "Access successful",
                        "users", users
                ));
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody User user){
        try {
            User newUser = userService.register(user);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of(
                            "success", true,
                            "message", "Registration successful",
                            "user", newUser
                    ));
        }
        catch(DataIntegrityViolationException e){
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "type", "Database error",
                    "message", e.getMessage()
            ));
        }cat
    }

    @PutMapping("/edit")
    public ResponseEntity<Map<String, Object>> edit(@RequestBody User updateUser){
        try {
            var user = userService.edit(updateUser);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of(
                            "success", true,
                            "message", "Registration successful",
                            "user", user
                    ));
        }  catch(IllegalArgumentException e){
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "type", "validation error",
                    "message", e.getMessage()
            ));
        } catch(RuntimeException e){
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "type", "runtime error",
                    "message", e.getMessage()
            ));
        }catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", e.getMessage()
            ));
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable Long id){
        userService.delete(id);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of(
                        "success", "true",
                        "message", "Deletetion successful"
                ));
    }


}
