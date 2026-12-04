package Model.Health;

import java.time.LocalDateTime;

public class Prescriptions {

    // Primary Key
    private long prescriptionId;
    // Basic Information
    private LocalDateTime prescribedAt;
    private String notes;
    // Foreign Keys
    private Long animalId;
    private Long organizationId;
    // Timestamps
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    // Clinical Information
    private String clinicalContext;
    private String clinicalPriority;
    private LocalDateTime observedAt;
    private String clinicalFindings;
    private String clinicalAssessment;
    private String clinicalRecommendations;
    // Follow-up Information
    private Boolean followupRequired;
    private LocalDateTime followupAt;
    private String clinicalReviewStatus;
    private String clinicalSource;
    // Record Information
    private String recordReference;
    private String recordSource;
    // Audit Information
    private Long recordedByUserId;
    private Long verifiedByUserId;
    private LocalDateTime verifiedAt;
    private LocalDateTime reviewDueAt;


    // DEFAULT CONSTRUCTOR
    public Prescriptions() {
    }

    // PARAMETERIZED CONSTRUCTOR
    public Prescriptions(long prescriptionId, LocalDateTime prescribedAt, String notes, Long animalId, Long organizationId, LocalDateTime createdAt, LocalDateTime updatedAt, String clinicalContext, String clinicalPriority, LocalDateTime observedAt, String clinicalFindings, String clinicalAssessment, String clinicalRecommendations, Boolean followupRequired, LocalDateTime followupAt, String clinicalReviewStatus, String clinicalSource, String recordReference, String recordSource, Long recordedByUserId, Long verifiedByUserId, LocalDateTime verifiedAt, LocalDateTime reviewDueAt) {

        this.prescriptionId = prescriptionId;
        this.prescribedAt = prescribedAt;
        this.notes = notes;
        this.animalId = animalId;
        this.organizationId = organizationId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.clinicalContext = clinicalContext;
        this.clinicalPriority = clinicalPriority;
        this.observedAt = observedAt;
        this.clinicalFindings = clinicalFindings;
        this.clinicalAssessment = clinicalAssessment;
        this.clinicalRecommendations = clinicalRecommendations;
        this.followupRequired = followupRequired;
        this.followupAt = followupAt;
        this.clinicalReviewStatus = clinicalReviewStatus;
        this.clinicalSource = clinicalSource;
        this.recordReference = recordReference;
        this.recordSource = recordSource;
        this.recordedByUserId = recordedByUserId;
        this.verifiedByUserId = verifiedByUserId;
        this.verifiedAt = verifiedAt;
        this.reviewDueAt = reviewDueAt;
    }


    // GETTERS AND SETTERS
    public long getPrescriptionId() {
        return prescriptionId;
    }

    public void setPrescriptionId(long prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    public LocalDateTime getPrescribedAt() {
        return prescribedAt;
    }

    public void setPrescribedAt(LocalDateTime prescribedAt) {
        this.prescribedAt = prescribedAt;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Long getAnimalId() {
        return animalId;
    }

    public void setAnimalId(Long animalId) {
        this.animalId = animalId;
    }

    public Long getOrganizationId() {
        return organizationId;
    }

    public void setOrganizationId(Long organizationId) {
        this.organizationId = organizationId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getClinicalContext() {
        return clinicalContext;
    }

    public void setClinicalContext(String clinicalContext) {
        this.clinicalContext = clinicalContext;
    }

    public String getClinicalPriority() {
        return clinicalPriority;
    }

    public void setClinicalPriority(String clinicalPriority) {
        this.clinicalPriority = clinicalPriority;
    }

    public LocalDateTime getObservedAt() {
        return observedAt;
    }

    public void setObservedAt(LocalDateTime observedAt) {
        this.observedAt = observedAt;
    }

    public String getClinicalFindings() {
        return clinicalFindings;
    }

    public void setClinicalFindings(String clinicalFindings) {
        this.clinicalFindings = clinicalFindings;
    }

    public String getClinicalAssessment() {
        return clinicalAssessment;
    }

    public void setClinicalAssessment(String clinicalAssessment) {
        this.clinicalAssessment = clinicalAssessment;
    }

    public String getClinicalRecommendations() {
        return clinicalRecommendations;
    }

    public void setClinicalRecommendations(String clinicalRecommendations) {
        this.clinicalRecommendations = clinicalRecommendations;
    }

    public Boolean getFollowupRequired() {
        return followupRequired;
    }

    public void setFollowupRequired(Boolean followupRequired) {
        this.followupRequired = followupRequired;
    }

    public LocalDateTime getFollowupAt() {
        return followupAt;
    }

    public void setFollowupAt(LocalDateTime followupAt) {
        this.followupAt = followupAt;
    }

    public String getClinicalReviewStatus() {
        return clinicalReviewStatus;
    }

    public void setClinicalReviewStatus(String clinicalReviewStatus) {
        this.clinicalReviewStatus = clinicalReviewStatus;
    }

    public String getClinicalSource() {
        return clinicalSource;
    }

    public void setClinicalSource(String clinicalSource) {
        this.clinicalSource = clinicalSource;
    }

    public String getRecordReference() {
        return recordReference;
    }

    public void setRecordReference(String recordReference) {
        this.recordReference = recordReference;
    }

    public String getRecordSource() {
        return recordSource;
    }

    public void setRecordSource(String recordSource) {
        this.recordSource = recordSource;
    }

    public Long getRecordedByUserId() {
        return recordedByUserId;
    }

    public void setRecordedByUserId(Long recordedByUserId) {
        this.recordedByUserId = recordedByUserId;
    }

    public Long getVerifiedByUserId() {
        return verifiedByUserId;
    }

    public void setVerifiedByUserId(Long verifiedByUserId) {
        this.verifiedByUserId = verifiedByUserId;
    }

    public LocalDateTime getVerifiedAt() {
        return verifiedAt;
    }

    public void setVerifiedAt(LocalDateTime verifiedAt) {
        this.verifiedAt = verifiedAt;
    }

    public LocalDateTime getReviewDueAt() {
        return reviewDueAt;
    }

    public void setReviewDueAt(LocalDateTime reviewDueAt) {
        this.reviewDueAt = reviewDueAt;
    }


    // TOSTRING
    @Override
    public String toString() {
        return "Prescriptions{" +
                "prescriptionId=" + prescriptionId +
                ", prescribedAt=" + prescribedAt +
                ", notes='" + notes + '\'' +
                ", animalId=" + animalId +
                ", organizationId=" + organizationId +
                ", clinicalContext='" + clinicalContext + '\'' +
                ", clinicalPriority='" + clinicalPriority + '\'' +
                ", clinicalFindings='" + clinicalFindings + '\'' +
                ", clinicalAssessment='" + clinicalAssessment + '\'' +
                ", followupRequired=" + followupRequired +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}