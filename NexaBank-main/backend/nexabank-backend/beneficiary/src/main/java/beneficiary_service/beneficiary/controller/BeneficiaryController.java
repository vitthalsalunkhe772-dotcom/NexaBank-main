package beneficiary_service.beneficiary.controller;
import beneficiary_service.beneficiary.dto.BeneficiaryRequest;
import beneficiary_service.beneficiary.entity.Beneficiary;
import beneficiary_service.beneficiary.service.BeneficiaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/beneficiaries") @RequiredArgsConstructor
public class BeneficiaryController {
    private final BeneficiaryService beneficiaryService;

    @PostMapping("/add")
    public Beneficiary addBeneficiary(@RequestBody BeneficiaryRequest request) { return beneficiaryService.addBeneficiary(request); }

    @PutMapping("/{id}/activate")
    public Beneficiary activate(@PathVariable Long id) { return beneficiaryService.activateBeneficiary(id); }

    @PutMapping("/{id}/block")
    public Beneficiary block(@PathVariable Long id) { return beneficiaryService.blockBeneficiary(id); }

    @DeleteMapping("/{id}")
    public Beneficiary delete(@PathVariable Long id) { return beneficiaryService.deleteBeneficiary(id); }

    @GetMapping("/{id}")
    public Beneficiary getById(@PathVariable Long id) { return beneficiaryService.getById(id); }

    @GetMapping("/user/{userId}")
    public List<Beneficiary> getByUserId(@PathVariable Long userId) { return beneficiaryService.getByUserId(userId); }

    @GetMapping("/user/{userId}/active")
    public List<Beneficiary> getActiveByUserId(@PathVariable Long userId) { return beneficiaryService.getActiveByUserId(userId); }

    @GetMapping
    public List<Beneficiary> getAll() { return beneficiaryService.getAll(); }
}
