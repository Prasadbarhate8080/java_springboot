package spring.first.spring.first.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import spring.first.spring.first.model.User;
import spring.first.spring.first.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // CREATE
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    // READ
    @GetMapping
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User deleted";
    }
}
