package dev.bhdn.meetigoeventservice.dto.event;

import dev.bhdn.meetigoeventservice.model.Event;
import java.time.LocalDateTime;
import java.util.Set;
import lombok.Data;

@Data
public class EventResponseDto {
    private Long id;
    private String title;
    private String description;
    private Long locationId;
    private boolean locationVisibility;
    private Long creatorId;
    private Set<Long> participantsIds;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Event.Status status;
}
