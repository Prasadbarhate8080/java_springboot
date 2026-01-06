package spring.first.spring.first.controller;
import spring.first.spring.first.security.*;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletResponse;

class PasswordClass {
    private String password;

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

@RestController
@RequestMapping("/encrypt")
public class HashPasswordApi {

    @PostMapping("/hashPassword")
    public PasswordClass hashPassword(@RequestBody PasswordClass passwordObj) {

        String hashedPassword =
                PasswordUtil.hashPassword(passwordObj.getPassword());

        passwordObj.setPassword(hashedPassword);

        return passwordObj;
    }
}
