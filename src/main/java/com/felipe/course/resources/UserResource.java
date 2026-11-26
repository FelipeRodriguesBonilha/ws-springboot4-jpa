package com.felipe.course.resources;

import com.felipe.course.entities.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/users")
public class UserResource {
    @GetMapping
    public ResponseEntity<User> findAll() {
        User u = new User(1L, "Felipe", "felipebonilha013@gmail.com", "18996953230", "senha123");
        return ResponseEntity.ok().body(u);
    }
}
