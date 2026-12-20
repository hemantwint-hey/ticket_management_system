package org.example.ticksy.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.OffsetDateTime;

@Entity
@Table(name = "system_settings")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class SystemSetting {
    @Id
    private Integer id = 1;

    @Column(name = "frt_low_max_hours", nullable = false)
    private Integer frtLowMaxHours = 12;

    @Column(name = "frt_medium_max_hours", nullable = false)
    private Integer frtMediumMaxHours = 20;

    @Column(name = "frt_high_max_hours", nullable = false)
    private Integer frtHighMaxHours = 24;

    @Column(name = "sla_low_max_hours", nullable = false)
    private Integer slaLowMaxHours = 20;

    @Column(name = "sla_medium_max_hours", nullable = false)
    private Integer slaMediumMaxHours = 45;

    @Column(name = "sla_high_max_hours", nullable = false)
    private Integer slaHighMaxHours = 70;

    @Column(name = "auto_escalate_priority", nullable = false)
    private boolean autoEscalatePriority = true;

    @Column(name = "auto_escalate_overbreached", nullable = false)
    private boolean autoEscalateOverbreached = true;

    @Column(name = "auto_archive_enabled", nullable = false)
    private boolean autoArchiveEnabled = false;

    @Column(name = "auto_archive_after_hours", nullable = false)
    private Integer autoArchiveAfterHours = 168;

    @Column(name = "notify_initial_agents_email", nullable = false)
    private boolean notifyInitialAgentsEmail = false;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;
}