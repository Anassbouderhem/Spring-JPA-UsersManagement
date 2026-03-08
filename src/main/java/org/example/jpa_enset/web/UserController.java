package org.example.jpa_enset.web;

import lombok.AllArgsConstructor;
import org.example.jpa_enset.entities.User;
import org.example.jpa_enset.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class UserController {
    private UserService userService;
    @GetMapping("/users/{username}")
    public User user(@PathVariable String username){
        User user=userService.findByUserName(username);
        return user;
    }
}
