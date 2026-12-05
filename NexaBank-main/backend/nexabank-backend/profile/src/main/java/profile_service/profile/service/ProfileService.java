package profile_service.profile.service;
import profile_service.profile.dto.ProfileRequest;
import profile_service.profile.entity.UserProfile;
import profile_service.profile.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service @RequiredArgsConstructor
public class ProfileService {
    private final UserProfileRepository profileRepository;

    public UserProfile createProfile(ProfileRequest request) {
        if (profileRepository.existsByUserId(request.getUserId()))
            throw new RuntimeException("Profile already exists for userId: " + request.getUserId());
        UserProfile profile = mapToProfile(new UserProfile(), request);
        profile.setCreatedAt(LocalDateTime.now());
        return profileRepository.save(profile);
    }

    public UserProfile updateProfile(Long userId, ProfileRequest request) {
        UserProfile profile = getByUserId(userId);
        mapToProfile(profile, request);
        profile.setUpdatedAt(LocalDateTime.now());
        return profileRepository.save(profile);
    }

    public UserProfile getByUserId(Long userId) {
        return profileRepository.findByUserId(userId).orElseThrow(() -> new RuntimeException("Profile not found for userId: " + userId));
    }

    public UserProfile getById(Long id) {
        return profileRepository.findById(id).orElseThrow(() -> new RuntimeException("Profile not found"));
    }

    public List<UserProfile> getAll() { return profileRepository.findAll(); }

    private UserProfile mapToProfile(UserProfile p, ProfileRequest r) {
        if (r.getFirstName() != null) p.setFirstName(r.getFirstName());
        if (r.getLastName() != null) p.setLastName(r.getLastName());
        if (r.getEmail() != null) p.setEmail(r.getEmail());
        if (r.getPhone() != null) p.setPhone(r.getPhone());
        if (r.getAlternatePhone() != null) p.setAlternatePhone(r.getAlternatePhone());
        if (r.getDateOfBirth() != null) p.setDateOfBirth(r.getDateOfBirth());
        if (r.getGender() != null) p.setGender(r.getGender().toUpperCase());
        if (r.getAddressLine1() != null) p.setAddressLine1(r.getAddressLine1());
        if (r.getAddressLine2() != null) p.setAddressLine2(r.getAddressLine2());
        if (r.getCity() != null) p.setCity(r.getCity());
        if (r.getState() != null) p.setState(r.getState());
        if (r.getPinCode() != null) p.setPinCode(r.getPinCode());
        if (r.getCountry() != null) p.setCountry(r.getCountry());
        if (r.getOccupation() != null) p.setOccupation(r.getOccupation());
        if (r.getAnnualIncome() != null) p.setAnnualIncome(r.getAnnualIncome());
        if (r.getPreferredLanguage() != null) p.setPreferredLanguage(r.getPreferredLanguage());
        p.setEmailNotifications(r.isEmailNotifications());
        p.setSmsNotifications(r.isSmsNotifications());
        if (r.getUserId() != null) p.setUserId(r.getUserId());
        return p;
    }
}
