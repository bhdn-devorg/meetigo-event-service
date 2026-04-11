package dev.bhdn.meetigoeventservice.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@Table(name = "events")
@SQLRestriction("is_deleted = false")
@SQLDelete(sql = "UPDATE events SET is_deleted = true WHERE id = ?")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Coordinates locationId;

    @Column(name = "location_visibility", nullable = false)
    private boolean locationVisibility = true;

    @Column(name = "creator_id", nullable = false)
    private Long creatorId;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "events_participants",
            joinColumns = @JoinColumn(name = "event_id"),
            inverseJoinColumns = @JoinColumn(name = "participant_id"))
    private Set<Participant> participantsIds = new HashSet<>();

    @Column(name = "start_date", nullable = false)
    private LocalDateTime startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDateTime endDate;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(name = "is_deleted")
    private boolean isDeleted = false;

    public enum Status {
        CREATED,
        STARTED,
        ENDED
    }
}
