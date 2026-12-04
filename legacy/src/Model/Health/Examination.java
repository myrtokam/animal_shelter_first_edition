package Model.Health;

import java.time.LocalDateTime;

public class Examination {

    // Primary Key
    private long examinationId;

    // Basic Information
    private String name;
    private String description;
    private String status;

    // Foreign Keys
    private Long medicalVisitId;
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

    // Default Constructor
    public Examination() {
    }

    // Parameterized Constructor
    public Examination(long examinationId, String name, String description, String status, Long medicalVisitId, Long organizationId, LocalDateTime createdAt, LocalDateTime updatedAt, String clinicalContext, String clinicalPriority, LocalDateTime observedAt, String clinicalFindings, String clinicalAssessment, String clinicalRecommendations, Boolean followupRequired, LocalDateTime followupAt, String clinicalReviewStatus, String clinicalSource, String recordReference, String recordSource, Long recordedByUserId, Long verifiedByUserId, LocalDateTime verifiedAt, LocalDateTime reviewDueAt) {

        this.examinationId = examinationId;
        this.name = name;
        this.description = description;
        this.status = status;
        this.medicalVisitId = medicalVisitId;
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
    public long getExaminationId() {
        return examinationId;
    }

    public void setExaminationId(long examinationId) {
        this.examinationId = examinationId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getMedicalVisitId() {
        return medicalVisitId;
    }

    public void setMedicalVisitId(Long medicalVisitId) {
        this.medicalVisitId = medicalVisitId;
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


    // toString
    @Override
    public String toString() {
        return "Examination{" +
                "examinationId=" + examinationId +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", status='" + status + '\'' +
                ", medicalVisitId=" + medicalVisitId +
                ", organizationId=" + organizationId +
                ", observedAt=" + observedAt +
                ", clinicalFindings='" + clinicalFindings + '\'' +
                '}';
    }
}