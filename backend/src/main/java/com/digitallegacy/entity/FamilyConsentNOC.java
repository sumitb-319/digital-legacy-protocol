package com.digitallegacy.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

/**
 * FamilyConsentNOC entity for managing No Objection Certificates and family consent documents.
 * Tracks document uploads, verification status, and legal approval.
 */
@Entity
@Table(name = "family_consent_noc", indexes = {
    @Index(name = "idx_user_id", columnList = "user_id"),
    @Index(name = "idx_verification_status", columnList = "verification_status")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FamilyConsentNOC {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 200)
    private String documentName;

    @Column(columnDefinition = "TEXT")
    private String documentDescription;

    @Column(length = 50)
    private String documentType; // NOC, DEATH_CERTIFICATE, WILL, POWER_OF_ATTORNEY, etc

    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String encryptedDocumentPath; // S3 path or encrypted local path

    @Column
    private Long fileSize;

    @Column(length = 100)
    private String fileHash; // SHA-256 hash for integrity verification

    @Column(nullable = false, length = 50)
    private String verificationStatus = "PENDING"; // PENDING, VERIFIED, REJECTED, REVISION_REQUESTED

    @Column(columnDefinition = "TEXT")
    private String verificationNotes;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime uploadedAt;

    @Column
    private LocalDateTime verifiedAt;

    @ManyToOne
    @JoinColumn(name = "verified_by_id")
    private User verifiedBy;

    @Column
    private Integer uploadRetryCount = 0;

    @Column
    private LocalDateTime expiryDate;

    // Document type constants
    public static final String TYPE_NOC = "NOC";
    public static final String TYPE_DEATH_CERTIFICATE = "DEATH_CERTIFICATE";
    public static final String TYPE_WILL = "WILL";
    public static final String TYPE_POWER_OF_ATTORNEY = "POWER_OF_ATTORNEY";
    public static final String TYPE_FAMILY_CONSENT = "FAMILY_CONSENT";
    public static final String TYPE_AFFIDAVIT = "AFFIDAVIT";
}
