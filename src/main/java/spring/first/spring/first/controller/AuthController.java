package spring.first.spring.first.controller;

import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletResponse;
import spring.first.spring.first.security.*;
import spring.first.spring.first.model.User;
import spring.first.spring.first.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Cookie;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public String register(@RequestBody User user) {

        if (userRepository.findByEmail(user.getEmail()) != null) {
            return "Email already registered";
        }

        String hashedPassword = PasswordUtil.hashPassword(user.getPassword());
        user.setPassword(hashedPassword);
        userRepository.save(user);
        return "User registered successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody User loginUser,
                        HttpServletResponse response) {

        User user = userRepository.findByEmail(loginUser.getEmail());

        if (user == null ||
            !PasswordUtil.matchPassword(
                    loginUser.getPassword(),
                    user.getPassword())) {

            throw new RuntimeException("Invalid credentials");
        }

        String token = JwtUtil.generateToken(
                user.getId(),
                user.getEmail()
        );

        response.addHeader(
                "Set-Cookie",
                "token=" + token + "; HttpOnly; Path=/; Max-Age=86400"
        );

        return "Login successful";
    }

    @PostMapping("/logout")
    public void logout(HttpServletResponse response) {
        response.addHeader(
            "Set-Cookie",
            "token=; Path=/; Max-Age=0"
        );
    }

    @GetMapping("/getCurrentUser")
    public User getCurrentUser(
            HttpServletRequest request,
            HttpServletResponse response
    ) {

    Cookie[] cookies = request.getCookies();

    if (cookies == null) {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        return null;
    }

    String token = null;

    for (Cookie cookie : cookies) {
        if ("token".equals(cookie.getName())) {
            token = cookie.getValue();
            break;
        }
    }

    if (token == null) {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        return null;
    }

    try {
        Long userId = JwtUtil.getUserIdFromToken(token);

        return userRepository.findById(userId).orElse(null);

    } catch (Exception e) {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        return null;
    }
}

}
