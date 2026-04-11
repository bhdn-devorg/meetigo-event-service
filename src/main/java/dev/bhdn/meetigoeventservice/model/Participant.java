package dev.bhdn.meetigoeventservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "participants")
public class Participant {
    @Id
    private Long user_id;
}