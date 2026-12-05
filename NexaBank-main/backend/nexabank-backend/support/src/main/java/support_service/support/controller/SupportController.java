package support_service.support.controller;

import support_service.support.dto.ResolutionRequest;
import support_service.support.dto.TicketRequest;
import support_service.support.entity.SupportTicket;
import support_service.support.service.SupportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/support")
@RequiredArgsConstructor
public class SupportController {

    private final SupportService supportService;

    @PostMapping("/raise")
    public SupportTicket raiseTicket(@RequestBody TicketRequest request) {
        return supportService.raiseTicket(request);
    }

    @PutMapping("/{id}/assign")
    public SupportTicket assignTicket(@PathVariable Long id, @RequestParam String agent) {
        return supportService.assignTicket(id, agent);
    }

    @PutMapping("/{id}/resolve")
    public SupportTicket resolveTicket(@PathVariable Long id, @RequestBody ResolutionRequest request) {
        return supportService.resolveTicket(id, request.getResolutionNote());
    }

    @PutMapping("/{id}/close")
    public SupportTicket closeTicket(@PathVariable Long id) {
        return supportService.closeTicket(id);
    }

    @PutMapping("/{id}/reopen")
    public SupportTicket reopenTicket(@PathVariable Long id) {
        return supportService.reopenTicket(id);
    }

    @GetMapping("/{id}")
    public SupportTicket getById(@PathVariable Long id) {
        return supportService.getById(id);
    }

    @GetMapping("/ticket/{ticketNumber}")
    public SupportTicket getByTicketNumber(@PathVariable String ticketNumber) {
        return supportService.getByTicketNumber(ticketNumber);
    }

    @GetMapping("/user/{userId}")
    public List<SupportTicket> getByUserId(@PathVariable Long userId) {
        return supportService.getByUserId(userId);
    }

    @GetMapping("/status/{status}")
    public List<SupportTicket> getByStatus(@PathVariable String status) {
        return supportService.getByStatus(status);
    }

    @GetMapping("/priority/{priority}")
    public List<SupportTicket> getByPriority(@PathVariable String priority) {
        return supportService.getByPriority(priority);
    }

    @GetMapping("/category/{category}")
    public List<SupportTicket> getByCategory(@PathVariable String category) {
        return supportService.getByCategory(category);
    }

    @GetMapping
    public List<SupportTicket> getAllTickets() {
        return supportService.getAllTickets();
    }
}
