package dev.bhdn.meetigoeventservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Data
@Entity
@Table(name = "coordinates")
@SQLRestriction("is_deleted = false")
@SQLDelete(sql = "UPDATE coordinates SET is_deleted = true WHERE id = ?")
public class Coordinate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double latitude;
    private double longitude;
    @Column(name = "is_deleted", nullable = false)
    private boolean isDeleted = false;
}
