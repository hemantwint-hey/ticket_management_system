package org.example.ticksy.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "teams",
        uniqueConstraints = @UniqueConstraint(
                name = "uq_team_departement_name",
                columnNames = {"departement_id","name"}
        )
)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 200)
    private String  name;

    @Column(length = 500)
    private String description;

    @Column(name = "deparetement_id")
    @JoinColumn(name = "departement_id",nullable = false)
    private Department departement;

    @Column(name = "is_active",nullable = false)
    private boolean isActive;

    @CreationTimestamp
    @Column(name = "created_at",nullable = false,updatable = false)
    private LocalDateTime createdAt;
}
