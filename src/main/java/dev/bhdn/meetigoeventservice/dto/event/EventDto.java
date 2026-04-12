package dev.bhdn.meetigoeventservice.dto.event;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class EventDto {
    private String title;
    private String description;
    private boolean locationVisibility;
    private Long creatorId;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
}
