package org.example.ticksy.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "departements")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Departement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true,length = 150)
    private String name;

    @Column(nullable = false,unique = true, length = 50)
    private String code;

    @Column(length =  500)
    private String description;

    @Column(name = "tat_hours")
    private Double tatHours;

    @Column(name  = "is_active")
    private boolean isActive;

    @CreationTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime created_at;

    @UpdateTimestamp
    @Column(name = "created_at", nullable = false)
    private LocalDateTime updated_at;


}
