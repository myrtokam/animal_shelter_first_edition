package Model.Health;

import java.time.LocalDateTime;

public class Treatment {
    private Long treatmentId;
    private Long treatmentProgressId;
    private Long parasiteTreatmentId;
    private Long treatmentPlanId;
    private Long animalId;
    private String treatmentName;
    private String description;
    private String status;
    private Long organizationId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String clinicalContext;
    private String clinicalPriority;
    private LocalDateTime observedAt;
    private String clinicalFindings;
    private String clinicalAssessment;
    private String clinicalRecommendations;
    private Boolean followupRequired;
    private LocalDateTime followupAt;
    private String clinicalReviewStatus;
    private String clinicalSource;
    private String recordReference;
    private String recordSource;
    private Long recordedByUserId;
    private Long verifiedByUserId;
    private LocalDateTime verifiedAt;
    private LocalDateTime reviewDueAt;
    private String treatmentType;

    public Treatment() {
    }

    public Treatment(Long treatmentId,
                     Long treatmentProgressId,
                     Long parasiteTreatmentId,
                     Long treatmentPlanId,
                     Long animalId,
                     String treatmentName,
                     String description,
                     String status,
                     Long organizationId,
                     LocalDateTime createdAt,
                     LocalDateTime updatedAt,
                     String clinicalContext,
                     String clinicalPriority,
                     LocalDateTime observedAt,
                     String clinicalFindings,
                     String clinicalAssessment,
                     String clinicalRecommendations,
                     Boolean followupRequired,
                     LocalDateTime followupAt,
                     String clinicalReviewStatus,
                     String clinicalSource,
                     String recordReference,
                     String recordSource,
                     Long recordedByUserId,
                     Long verifiedByUserId,
                     LocalDateTime verifiedAt,
                     LocalDateTime reviewDueAt,
                     String treatmentType) {
        this.treatmentId = treatmentId;
        this.treatmentProgressId = treatmentProgressId;
        this.parasiteTreatmentId = parasiteTreatmentId;
        this.treatmentPlanId = treatmentPlanId;
        this.animalId = animalId;
        this.treatmentName = treatmentName;
        this.description = description;
        this.status = status;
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
        this.treatmentType = treatmentType;
    }

    public Long getTreatmentId() {
        return treatmentId;
    }

    public void setTreatmentId(Long treatmentId) {
        this.treatmentId = treatmentId;
    }

    public Long getTreatmentProgressId() {
        return treatmentProgressId;
    }

    public void setTreatmentProgressId(Long treatmentProgressId) {
        this.treatmentProgressId = treatmentProgressId;
    }

    public Long getParasiteTreatmentId() {
        return parasiteTreatmentId;
    }

    public void setParasiteTreatmentId(Long parasiteTreatmentId) {
        this.parasiteTreatmentId = parasiteTreatmentId;
    }

    public Long getTreatmentPlanId() {
        return treatmentPlanId;
    }

    public void setTreatmentPlanId(Long treatmentPlanId) {
        this.treatmentPlanId = treatmentPlanId;
    }

    public Long getAnimalId() {
        return animalId;
    }

    public void setAnimalId(Long animalId) {
        this.animalId = animalId;
    }

    public String getTreatmentName() {
        return treatmentName;
    }

    public void setTreatmentName(String treatmentName) {
        this.treatmentName = treatmentName;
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

    public String getTreatmentType() {
        return treatmentType;
    }

    public void setTreatmentType(String treatmentType) {
        this.treatmentType = treatmentType;
    }

    public boolean isActive() {
        return "ACTIVE".equalsIgnoreCase(status);
    }

    public boolean isCompleted() {
        return "COMPLETED".equalsIgnoreCase(status);
    }

    public boolean isCancelled() {
        return "CANCELLED".equalsIgnoreCase(status);
    }

    public boolean needsReview() {
        return reviewDueAt != null && !reviewDueAt.isAfter(LocalDateTime.now());
    }

    public boolean requiresFollowup() {
        return Boolean.TRUE.equals(followupRequired);
    }

    @Override
    public String toString() {
        return "Treatment{type=" + treatmentType + ", plan=" + treatmentId + ", progress=" + treatmentProgressId + ", parasite=" + parasiteTreatmentId + ", animal=" + animalId + ", name=" + treatmentName + ", status=" + status + "}";
    }
}
