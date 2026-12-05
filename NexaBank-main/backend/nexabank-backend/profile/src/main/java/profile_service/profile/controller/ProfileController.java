package profile_service.profile.controller;
import profile_service.profile.dto.ProfileRequest;
import profile_service.profile.entity.UserProfile;
import profile_service.profile.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/profiles") @RequiredArgsConstructor
public class ProfileController {
    private final ProfileService profileService;

    @PostMapping("/create")
    public UserProfile createProfile(@RequestBody ProfileRequest request) { return profileService.createProfile(request); }

    @PutMapping("/user/{userId}")
    public UserProfile updateProfile(@PathVariable Long userId, @RequestBody ProfileRequest request) { return profileService.updateProfile(userId, request); }

    @GetMapping("/user/{userId}")
    public UserProfile getByUserId(@PathVariable Long userId) { return profileService.getByUserId(userId); }

    @GetMapping("/{id}")
    public UserProfile getById(@PathVariable Long id) { return profileService.getById(id); }

    @GetMapping
    public List<UserProfile> getAll() { return profileService.getAll(); }
}
