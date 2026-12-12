package org.example.ticksy.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.OffsetDateTime;

@Entity
@Table(name = "support_email_accounts")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class SupportEmailAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "email_address", nullable = false, unique = true, length = 255)
    private String emailAddress;

    @Column(name = "display_name", length = 150)
    private String displayName;

    @Column(name = "imap_host", nullable = false, length = 255)
    private String imapHost;

    @Column(name = "imap_port", nullable = false)
    private Integer imapPort = 993;

    @Column(name = "imap_username", nullable = false, length = 255)
    private String imapUsername;

    @Column(name = "imap_password", nullable = false, length = 512)
    private String imapPassword;

    @Column(name = "use_ssl", nullable = false)
    private boolean useSsl = true;

    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    @Column(name = "last_checked_at")
    private OffsetDateTime lastCheckedAt;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;
}