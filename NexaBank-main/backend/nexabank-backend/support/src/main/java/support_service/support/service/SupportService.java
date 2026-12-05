package support_service.support.service;

import support_service.support.dto.TicketRequest;
import support_service.support.entity.SupportTicket;
import support_service.support.repository.SupportTicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class SupportService {

    private final SupportTicketRepository ticketRepository;

    public SupportTicket raiseTicket(TicketRequest request) {
        SupportTicket ticket = new SupportTicket();
        ticket.setUserId(request.getUserId());
        ticket.setTicketNumber(generateTicketNumber());
        ticket.setCategory(request.getCategory().toUpperCase());
        ticket.setSubject(request.getSubject());
        ticket.setDescription(request.getDescription());
        ticket.setPriority(request.getPriority().toUpperCase());
        ticket.setStatus("OPEN");
        ticket.setCreatedAt(LocalDateTime.now());
        return ticketRepository.save(ticket);
    }

    public SupportTicket assignTicket(Long id, String agentName) {
        SupportTicket ticket = getById(id);
        ticket.setAssignedTo(agentName);
        ticket.setStatus("IN_PROGRESS");
        ticket.setUpdatedAt(LocalDateTime.now());
        return ticketRepository.save(ticket);
    }

    public SupportTicket resolveTicket(Long id, String resolutionNote) {
        SupportTicket ticket = getById(id);
        if (ticket.getStatus().equals("RESOLVED") || ticket.getStatus().equals("CLOSED"))
            throw new RuntimeException("Ticket is already " + ticket.getStatus());
        ticket.setStatus("RESOLVED");
        ticket.setResolutionNote(resolutionNote);
        ticket.setResolvedAt(LocalDateTime.now());
        ticket.setUpdatedAt(LocalDateTime.now());
        return ticketRepository.save(ticket);
    }

    public SupportTicket closeTicket(Long id) {
        SupportTicket ticket = getById(id);
        if (ticket.getStatus().equals("CLOSED")) throw new RuntimeException("Ticket is already closed");
        ticket.setStatus("CLOSED");
        ticket.setClosedAt(LocalDateTime.now());
        ticket.setUpdatedAt(LocalDateTime.now());
        return ticketRepository.save(ticket);
    }

    public SupportTicket reopenTicket(Long id) {
        SupportTicket ticket = getById(id);
        if (ticket.getStatus().equals("OPEN")) throw new RuntimeException("Ticket is already open");
        ticket.setStatus("OPEN");
        ticket.setUpdatedAt(LocalDateTime.now());
        return ticketRepository.save(ticket);
    }

    public SupportTicket getById(Long id) {
        return ticketRepository.findById(id).orElseThrow(() -> new RuntimeException("Ticket not found with id: " + id));
    }

    public SupportTicket getByTicketNumber(String ticketNumber) {
        return ticketRepository.findByTicketNumber(ticketNumber)
                .orElseThrow(() -> new RuntimeException("Ticket not found: " + ticketNumber));
    }

    public List<SupportTicket> getByUserId(Long userId) {
        return ticketRepository.findByUserId(userId);
    }

    public List<SupportTicket> getByStatus(String status) {
        return ticketRepository.findByStatus(status);
    }

    public List<SupportTicket> getByPriority(String priority) {
        return ticketRepository.findByPriority(priority);
    }

    public List<SupportTicket> getByCategory(String category) {
        return ticketRepository.findByCategory(category);
    }

    public List<SupportTicket> getAllTickets() {
        return ticketRepository.findAll();
    }

    private String generateTicketNumber() {
        return "TKT" + String.format("%08d", new Random().nextInt(100000000));
    }
}
