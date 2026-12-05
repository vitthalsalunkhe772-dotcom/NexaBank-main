package support_service.support.dto;

import lombok.Data;

@Data
public class TicketRequest {
    private Long userId;
    private String category;
    private String subject;
    private String description;
    private String priority;
}
