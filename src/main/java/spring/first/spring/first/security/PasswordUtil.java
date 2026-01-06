package spring.first.spring.first.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordUtil {

    private static final BCryptPasswordEncoder encoder =
        new BCryptPasswordEncoder(10);

    public static String hashPassword(String password) {
        return encoder.encode(password);
    }

    public static boolean matchPassword(String password, String hashed) {
        return encoder.matches(password, hashed);
    }
}
