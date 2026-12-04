
package Model.Health;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class MedicalCondition {

    // =====================================================
    // PRIMARY KEY
    // =====================================================

    private long conditionID;

    // =====================================================
    // FOREIGN KEYS
    // =====================================================

    private Long animalId;
    private Long organizationId;
    private Long veterinarianId;
    private Long medicalRecordId;
    private Long recordedByUserId;

    // =====================================================
    // VETERINARIAN INFORMATION - JOIN
    // =====================================================

    private String veterinarianName;

    // =====================================================
    // BASIC CONDITION INFORMATION
    // =====================================================

    private String conditionName;
    private String description;
    private String status;
    private String conditionCode;
    private String diagnosisStatus;
    private Boolean chronic;
    private String notes;

    // =====================================================
    // DATES
    // =====================================================

    private LocalDate diagnosisDate;
    private LocalDate onsetDate;
    private LocalDateTime resolvedAt;
    private LocalDateTime observedAt;

    // =====================================================
    // CLINICAL INFORMATION
    // =====================================================

    private String clinicalContext;
    private String clinicalPriority;
    private String clinicalFindings;
    private String clinicalAssessment;
    private String clinicalRecommendations;
    private String clinicalReviewStatus;
    private String clinicalSource;

    // =====================================================
    // FOLLOW-UP INFORMATION
    // =====================================================

    private Boolean followupRequired;
    private LocalDateTime followupAt;

    // =====================================================
    // MEDICAL DOCUMENTATION
    // =====================================================

    private LocalDateTime veterinarySignoffAt;
    private String medicalEvidenceRef;
    private String medicalCaseReference;

    // =====================================================
    // AUDIT INFORMATION
    // =====================================================

    private String recordReference;
    private String recordSource;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // =====================================================
    // CONSTRUCTORS
    // =====================================================

    public MedicalCondition() {
    }

    public MedicalCondition(
            long conditionID,
            Long animalId,
            Long organizationId,
            Long veterinarianId,
            Long medicalRecordId,
            Long recordedByUserId,
            String conditionName,
            String description,
            String status,
            String conditionCode,
            String diagnosisStatus,
            Boolean chronic,
            String notes,
            LocalDate diagnosisDate,
            LocalDate onsetDate,
            LocalDateTime resolvedAt,
            LocalDateTime observedAt,
            String clinicalContext,
            String clinicalPriority,
            String clinicalFindings,
            String clinicalAssessment,
            String clinicalRecommendations,
            String clinicalReviewStatus,
            String clinicalSource,
            Boolean followupRequired,
            LocalDateTime followupAt,
            LocalDateTime veterinarySignoffAt,
            String medicalEvidenceRef,
            String medicalCaseReference,
            String recordReference,
            String recordSource,
            LocalDateTime createdAt,
            LocalDateTime updatedAt,
            String veterinarianName) {

        this.conditionID = conditionID;
        this.animalId = animalId;
        this.organizationId = organizationId;
        this.veterinarianId = veterinarianId;
        this.medicalRecordId = medicalRecordId;
        this.recordedByUserId = recordedByUserId;
        this.conditionName = conditionName;
        this.description = description;
        this.status = status;
        this.conditionCode = conditionCode;
        this.diagnosisStatus = diagnosisStatus;
        this.chronic = chronic;
        this.notes = notes;
        this.diagnosisDate = diagnosisDate;
        this.onsetDate = onsetDate;
        this.resolvedAt = resolvedAt;
        this.observedAt = observedAt;
        this.clinicalContext = clinicalContext;
        this.clinicalPriority = clinicalPriority;
        this.clinicalFindings = clinicalFindings;
        this.clinicalAssessment = clinicalAssessment;
        this.clinicalRecommendations = clinicalRecommendations;
        this.clinicalReviewStatus = clinicalReviewStatus;
        this.clinicalSource = clinicalSource;
        this.followupRequired = followupRequired;
        this.followupAt = followupAt;
        this.veterinarySignoffAt = veterinarySignoffAt;
        this.medicalEvidenceRef = medicalEvidenceRef;
        this.medicalCaseReference = medicalCaseReference;
        this.recordReference = recordReference;
        this.recordSource = recordSource;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.veterinarianName = veterinarianName;
    }

    // =====================================================
    // GETTERS AND SETTERS - PRIMARY KEY
    // =====================================================

    public long getConditionID() {
        return conditionID;
    }

    public void setConditionID(long conditionID) {
        this.conditionID = conditionID;
    }

    // =====================================================
    // GETTERS AND SETTERS - FOREIGN KEYS
    // =====================================================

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

    public Long getVeterinarianId() {
        return veterinarianId;
    }

    public void setVeterinarianId(Long veterinarianId) {
        this.veterinarianId = veterinarianId;
    }

    public Long getMedicalRecordId() {
        return medicalRecordId;
    }

    public void setMedicalRecordId(Long medicalRecordId) {
        this.medicalRecordId = medicalRecordId;
    }

    public Long getRecordedByUserId() {
        return recordedByUserId;
    }

    public void setRecordedByUserId(Long recordedByUserId) {
        this.recordedByUserId = recordedByUserId;
    }

    // =====================================================
    // GETTERS AND SETTERS - VETERINARIAN
    // =====================================================

    public String getVeterinarianName() {
        return veterinarianName;
    }

    public void setVeterinarianName(String veterinarianName) {
        this.veterinarianName = veterinarianName;
    }

    // =====================================================
    // GETTERS AND SETTERS - BASIC INFORMATION
    // =====================================================

    public String getConditionName() {
        return conditionName;
    }

    public void setConditionName(String conditionName) {
        this.conditionName = conditionName;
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

    public String getConditionCode() {
        return conditionCode;
    }

    public void setConditionCode(String conditionCode) {
        this.conditionCode = conditionCode;
    }

    public String getDiagnosisStatus() {
        return diagnosisStatus;
    }

    public void setDiagnosisStatus(String diagnosisStatus) {
        this.diagnosisStatus = diagnosisStatus;
    }

    public Boolean getChronic() {
        return chronic;
    }

    public void setClinicalRecommendations(
            String clinicalRecommendations) {

        this.clinicalRecommendations = clinicalRecommendations;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    // =====================================================
    // GETTERS AND SETTERS - DATES
    // =====================================================

    public LocalDate getDiagnosisDate() {
        return diagnosisDate;
    }

    public void setDiagnosisDate(LocalDate diagnosisDate) {
        this.diagnosisDate = diagnosisDate;
    }

    public LocalDate getOnsetDate() {
        return onsetDate;
    }

    public void setOnsetDate(LocalDate onsetDate) {
        this.onsetDate = onsetDate;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    public void setResolvedAt(LocalDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }

    public LocalDateTime getObservedAt() {
        return observedAt;
    }

    public void setObservedAt(LocalDateTime observedAt) {
        this.observedAt = observedAt;
    }

    // =====================================================
    // GETTERS AND SETTERS - CLINICAL INFORMATION
    // =====================================================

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

    public void setClinicalReviewStatus(
            String clinicalReviewStatus) {

        this.clinicalReviewStatus = clinicalReviewStatus;
    }

    public String getClinicalReviewStatus() {
        return clinicalReviewStatus;
    }

    public void setVeterinarySignoffAt(
            LocalDateTime veterinarySignoffAt) {

        this.veterinarySignoffAt = veterinarySignoffAt;
    }

    public String getClinicalSource() {
        return clinicalSource;
    }

    public void setClinicalSource(String clinicalSource) {
        this.clinicalSource = clinicalSource;
    }

    // =====================================================
    // GETTERS AND SETTERS - FOLLOW-UP
    // =====================================================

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

    // =====================================================
    // GETTERS AND SETTERS - MEDICAL DOCUMENTATION
    // =====================================================

    public LocalDateTime getVeterinarySignoffAt() {
        return veterinarySignoffAt;
    }

    public void setMedicalCaseReference(
            String medicalCaseReference) {

        this.medicalCaseReference = medicalCaseReference;
    }

    public String getMedicalEvidenceRef() {
        return medicalEvidenceRef;
    }

    public void setMedicalEvidenceRef(String medicalEvidenceRef) {
        this.medicalEvidenceRef = medicalEvidenceRef;
    }

    public String getMedicalCaseReference() {
        return medicalCaseReference;
    }

    // Ελέγχει εάν η πάθηση είναι ενεργή.
    public boolean isActive() {
        return "ACTIVE".equalsIgnoreCase(status);
    }

    // =====================================================
    // GETTERS AND SETTERS - AUDIT INFORMATION
    // =====================================================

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

    // =====================================================
    // CONDITION STATUS METHODS
    // =====================================================

    // Ελέγχει εάν η πάθηση έχει υποχωρήσει.
    public boolean isResolved() {
        return "RESOLVED".equalsIgnoreCase(status);
    }

    // Ελέγχει εάν η πάθηση βρίσκεται σε ύφεση.
    public boolean isRemission() {
        return "REMISSION".equalsIgnoreCase(status);
    }

    // Ελέγχει εάν η πάθηση έχει επανεμφανιστεί.
    public boolean isRecurrent() {
        return "RECURRENT".equalsIgnoreCase(status);
    }

    // Ελέγχει εάν η εγγραφή βρίσκεται σε εκκρεμότητα.
    public boolean isPending() {
        return "PENDING".equalsIgnoreCase(status);
    }

    // Ελέγχει εάν η εγγραφή έχει ολοκληρωθεί.
    public boolean isCompleted() {
        return "COMPLETED".equalsIgnoreCase(status);
    }

    // Ελέγχει εάν η εγγραφή βρίσκεται υπό αξιολόγηση.
    public boolean isInReview() {
        return "IN_REVIEW".equalsIgnoreCase(status);
    }

    // Ελέγχει εάν η πάθηση είναι χρόνια.
    public boolean isChronic() {
        return Boolean.TRUE.equals(chronic);
    }

    // =====================================================
    // CHRONIC CONDITION METHODS
    // =====================================================

    public void setChronic(Boolean chronic) {
        this.chronic = chronic;
    }

    // Ελέγχει εάν δεν έχει προσδιοριστεί η χρονιότητα.
    public boolean isChronicityUnknown() {
        return chronic == null;
    }

    // =====================================================
    // DIAGNOSIS STATUS METHODS
    // =====================================================

    // Επιβεβαιωμένη διάγνωση.
    public boolean isConfirmed() {
        return "CONFIRMED".equalsIgnoreCase(diagnosisStatus);
    }

    // Πιθανή διάγνωση.
    public boolean isSuspected() {
        return "SUSPECTED".equalsIgnoreCase(diagnosisStatus);
    }

    // Διάγνωση που έχει αποκλειστεί.
    public boolean isRuledOut() {
        return "RULED_OUT".equalsIgnoreCase(diagnosisStatus);
    }

    // =====================================================
    // CLINICAL PRIORITY METHODS
    // =====================================================

    public boolean isRoutine() {
        return "ROUTINE".equalsIgnoreCase(clinicalPriority);
    }

    public boolean isUrgent() {
        return "URGENT".equalsIgnoreCase(clinicalPriority);
    }

    public boolean isEmergency() {
        return "EMERGENCY".equalsIgnoreCase(clinicalPriority)
                || "CRITICAL".equalsIgnoreCase(clinicalPriority);
    }

    public boolean isCritical() {
        return "CRITICAL".equalsIgnoreCase(clinicalPriority);
    }

    // =====================================================
    // FOLLOW-UP METHODS
    // =====================================================

    // Ελέγχει εάν απαιτείται επανεξέταση.
    public boolean requiresFollowup() {
        return Boolean.TRUE.equals(followupRequired);
    }

    // Ελέγχει εάν έχει παρέλθει η ημερομηνία επανεξέτασης.
    public boolean isFollowupOverdue() {

        return requiresFollowup()
                && followupAt != null
                && followupAt.isBefore(LocalDateTime.now());
    }

    // =====================================================
    // MEDICAL DOCUMENTATION METHODS
    // =====================================================

    // Ελέγχει εάν έχει καταγραφεί κτηνιατρική έγκριση.
    public boolean isSignedOff() {
        return veterinarySignoffAt != null;
    }

    // Ελέγχει εάν υπάρχει αναφορά σε ιατρικό τεκμήριο.
    public boolean hasMedicalEvidence() {

        return medicalEvidenceRef != null
                && !medicalEvidenceRef.isBlank();
    }

    // =====================================================
    // TO STRING
    // =====================================================

    @Override
    public String toString() {

        return "MedicalCondition{" +
                "conditionID=" + conditionID +
                ", animalId=" + animalId +
                ", organizationId=" + organizationId +
                ", veterinarianId=" + veterinarianId +
                ", veterinarianName='" + veterinarianName + '\'' +
                ", medicalRecordId=" + medicalRecordId +
                ", conditionName='" + conditionName + '\'' +
                ", status='" + status + '\'' +
                ", conditionCode='" + conditionCode + '\'' +
                ", diagnosisStatus='" + diagnosisStatus + '\'' +
                ", chronic=" + chronic +
                ", clinicalPriority='" + clinicalPriority + '\'' +
                ", diagnosisDate=" + diagnosisDate +
                ", onsetDate=" + onsetDate +
                ", resolvedAt=" + resolvedAt +
                ", followupRequired=" + followupRequired +
                ", followupAt=" + followupAt +
                ", veterinarySignoffAt=" + veterinarySignoffAt +
                '}';
    }
}

