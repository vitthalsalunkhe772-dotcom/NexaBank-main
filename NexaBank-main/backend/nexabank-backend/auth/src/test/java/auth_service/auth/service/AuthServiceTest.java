package auth_service.auth.service;

import auth_service.auth.config.JwtUtil;
import auth_service.auth.entity.User;
import auth_service.auth.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock private UserRepository userRepository;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private JwtUtil jwtUtil;
    @Mock private StringRedisTemplate redisTemplate;
    @Mock private ValueOperations<String, String> valueOps;

    @InjectMocks private AuthService authService;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setEmail("test@bank.com");
        testUser.setPassword("hashed_password");
        testUser.setRole("USER");
    }

    @Test
    void register_success() {
        when(userRepository.findByEmail("new@bank.com")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("secret")).thenReturn("hashed");
        authService.register("new@bank.com", "secret");
        verify(userRepository).save(argThat(u ->
            u.getEmail().equals("new@bank.com") && u.getPassword().equals("hashed") && u.getRole().equals("USER")));
    }

    @Test
    void register_duplicateEmail_throwsIllegalArgument() {
        when(userRepository.findByEmail("test@bank.com")).thenReturn(Optional.of(testUser));
        assertThatThrownBy(() -> authService.register("test@bank.com", "pass"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("already exists");
    }

    @Test
    void login_success_returnsToken() {
        when(userRepository.findByEmail("test@bank.com")).thenReturn(Optional.of(testUser));
        when(passwordEncoder.matches("secret", "hashed_password")).thenReturn(true);
        when(jwtUtil.generateToken("test@bank.com")).thenReturn("jwt.token");
        assertThat(authService.login("test@bank.com", "secret")).isEqualTo("jwt.token");
    }

    @Test
    void login_userNotFound_throws() {
        when(userRepository.findByEmail("ghost@bank.com")).thenReturn(Optional.empty());
        assertThatThrownBy(() -> authService.login("ghost@bank.com", "pass"))
            .isInstanceOf(RuntimeException.class).hasMessageContaining("not found");
    }

    @Test
    void login_wrongPassword_throws() {
        when(userRepository.findByEmail("test@bank.com")).thenReturn(Optional.of(testUser));
        when(passwordEncoder.matches("wrong", "hashed_password")).thenReturn(false);
        assertThatThrownBy(() -> authService.login("test@bank.com", "wrong"))
            .isInstanceOf(RuntimeException.class).hasMessageContaining("Invalid");
    }

    @Test
    void logout_blacklistsToken() {
        when(redisTemplate.opsForValue()).thenReturn(valueOps);
        when(jwtUtil.getExpirationSeconds("raw.token")).thenReturn(3600L);
        String result = authService.logout("Bearer raw.token");
        assertThat(result).contains("successfully");
        verify(valueOps).set(eq("blacklist:raw.token"), eq("logged_out"), eq(3600L), any());
    }

    @Test
    void isTokenBlacklisted_true() {
        when(redisTemplate.hasKey("blacklist:t")).thenReturn(true);
        assertThat(authService.isTokenBlacklisted("t")).isTrue();
    }

    @Test
    void isTokenBlacklisted_false() {
        when(redisTemplate.hasKey("blacklist:t")).thenReturn(false);
        assertThat(authService.isTokenBlacklisted("t")).isFalse();
    }
}
