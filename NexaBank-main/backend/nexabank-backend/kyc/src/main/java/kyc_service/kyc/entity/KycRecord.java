package kyc_service.kyc.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "kyc_records")
public class KycRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String fullName;
    private String email;
    private String phone;
    private String dateOfBirth;         // DD-MM-YYYY
    private String gender;              // MALE, FEMALE, OTHER
    private String nationality;

    // Identity Documents
    private String documentType;        // AADHAR, PAN, PASSPORT, DRIVING_LICENSE
    private String documentNumber;
    private LocalDate documentExpiry;

    // Address
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String pinCode;
    private String country;

    // KYC Status
    private String status;              // PENDING, VERIFIED, REJECTED, EXPIRED
    private String rejectionReason;

    private LocalDateTime submittedAt;
    private LocalDateTime verifiedAt;
    private LocalDateTime updatedAt;
}
