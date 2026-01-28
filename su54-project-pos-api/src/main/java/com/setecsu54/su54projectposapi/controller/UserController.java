package com.setecsu54.su54projectposapi.controller;

import com.setecsu54.su54projectposapi.models.User;
import com.setecsu54.su54projectposapi.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping
public class UserController {
    @Autowired
    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping("/")
    public ResponseEntity<?> getUserAll(){
        var users=this.userService.getUserAll();
        return  ResponseEntity.ok(users);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> findUserById(int id){
        var user=this.userService.findUserById(id);
        return ResponseEntity.ok(user);
    }
    @PostMapping("")
    public ResponseEntity<?> createUser(@RequestBody User user){
        this.userService.createUser(user);
        Map<String,Object> response=new HashMap<>();
        response.put("message","User created successfully");
        return ResponseEntity.ok(response);
    }
    @PutMapping ("/{id}")
    public ResponseEntity<?> updateUserById(@PathVariable int id , @RequestBody User user){
        this.userService.updateUserById(id ,user);
        Map<String,Object> response=new HashMap<>();
        response.put("message","User updated successfully");
        return ResponseEntity.ok(response);
    }
    @DeleteMapping ("/{id}")
    public ResponseEntity<?> deleteUserById(@PathVariable int id){
        this.userService.deleteUserById(id );
        Map<String,Object> response=new HashMap<>();
        response.put("message","User deleted successfully");
        return ResponseEntity.ok(response);
    }
}
