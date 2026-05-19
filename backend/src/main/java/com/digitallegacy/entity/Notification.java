package com.digitallegacy.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

/**
 * Notification entity for system notifications.
 * Tracks notifications for users including inactivity warnings, claims, verifications, etc.
 */
@Entity
@Table(name = "notifications", indexes = {
    @Index(name = "idx_recipient_id", columnList = "recipient_id"),
    @Index(name = "idx_notification_type", columnList = "notification_type"),
    @Index(name = "idx_is_read", columnList = "is_read")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String notificationType; // INACTIVITY_WARNING, GRACE_PERIOD, CLAIM_SUBMITTED, 
                                      // CLAIM_APPROVED, DOCUMENT_VERIFIED, DISPUTE_RAISED, etc

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @ManyToOne
    @JoinColumn(name = "recipient_id", nullable = false)
    private User recipient;

    @Column(length = 100)
    private String recipientEmail;

    @Column
    private Long relatedAssetId; // Link to related asset if applicable

    @Column
    private Long relatedClaimId; // Link to related claim if applicable

    @Column
    private Long relatedUserId; // Link to related user if applicable

    @Column(nullable = false)
    private Boolean isRead = false;

    @Column(nullable = false)
    private Boolean emailSent = false;

    @Column
    private LocalDateTime emailSentAt;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column
    private LocalDateTime readAt;

    @Column(length = 500)
    private String actionUrl; // URL to related resource, e.g., "/claims/5"

    // Notification type constants
    public static final String TYPE_INACTIVITY_WARNING = "INACTIVITY_WARNING";
    public static final String TYPE_GRACE_PERIOD = "GRACE_PERIOD";
    public static final String TYPE_CLAIM_SUBMITTED = "CLAIM_SUBMITTED";
    public static final String TYPE_CLAIM_APPROVED = "CLAIM_APPROVED";
    public static final String TYPE_CLAIM_REJECTED = "CLAIM_REJECTED";
    public static final String TYPE_DOCUMENT_VERIFIED = "DOCUMENT_VERIFIED";
    public static final String TYPE_DOCUMENT_REJECTED = "DOCUMENT_REJECTED";
    public static final String TYPE_DISPUTE_RAISED = "DISPUTE_RAISED";
    public static final String TYPE_DISPUTE_RESOLVED = "DISPUTE_RESOLVED";
    public static final String TYPE_ACCOUNT_DECEASED = "ACCOUNT_DECEASED";
}
