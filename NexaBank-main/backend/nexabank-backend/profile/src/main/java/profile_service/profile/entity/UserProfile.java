package profile_service.profile.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity @Data @Table(name="user_profiles")
public class UserProfile {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String alternatePhone;
    private String dateOfBirth;
    private String gender;
    private String profilePhotoUrl;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String pinCode;
    private String country;
    private String occupation;
    private String annualIncome;
    private String preferredLanguage;
    private boolean emailNotifications;
    private boolean smsNotifications;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
