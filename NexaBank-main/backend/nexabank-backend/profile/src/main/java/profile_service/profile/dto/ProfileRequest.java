package profile_service.profile.dto;
import lombok.Data;

@Data
public class ProfileRequest {
    private Long userId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String alternatePhone;
    private String dateOfBirth;
    private String gender;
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
}
