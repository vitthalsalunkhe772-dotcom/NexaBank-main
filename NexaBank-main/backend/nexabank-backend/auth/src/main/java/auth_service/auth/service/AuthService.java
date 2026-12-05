package auth_service.auth.service;

import auth_service.auth.entity.User;
import auth_service.auth.repository.UserRepository;
import auth_service.auth.config.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final StringRedisTemplate redisTemplate;

    public void register(String email, String password) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Email already exists: " + email);
        }
        User user = new User();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("USER");
        userRepository.save(user);
    }

    public String login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (!passwordEncoder.matches(password, user.getPassword()))
            throw new RuntimeException("Invalid credentials");
        return jwtUtil.generateToken(email);
    }

    public String logout(String token) {
        String cleanToken = token.startsWith("Bearer ") ? token.substring(7) : token;
        long expirySeconds = jwtUtil.getExpirationSeconds(cleanToken);
        redisTemplate.opsForValue().set(
            "blacklist:" + cleanToken,
            "logged_out",
            expirySeconds > 0 ? expirySeconds : 3600,
            TimeUnit.SECONDS
        );
        return "Logged out successfully";
    }

    public boolean isTokenBlacklisted(String token) {
        return Boolean.TRUE.equals(redisTemplate.hasKey("blacklist:" + token));
    }
}
