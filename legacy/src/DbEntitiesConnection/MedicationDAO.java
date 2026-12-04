package DbEntitiesConnection;

import Model.Health.Medication;
import Util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
public class MedicationDAO {
    public void testConnection() throws SQLException {
        try (Connection c = DatabaseConnection.getConnection()) {
            System.out.println("Connection successful");
        }
    }

    private List<Medication> query(String sql, Mapper mapper, Object... args) throws SQLException {
        List<Medication> result = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            bind(ps, args);
            try (ResultSet r = ps.executeQuery()) {
                while (r.next()) result.add(mapper.map(r));
            }
        }
        return result;
    }

    private void bind(PreparedStatement ps, Object... args) throws SQLException {
        for (int i = 0; i < args.length; i++) ps.setObject(i + 1, args[i]);
    }

    private long insert(String sql, Object... args) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            bind(ps, args);
            if (ps.executeUpdate() != 1) throw new SQLException("Insert failed");
            try (ResultSet r = ps.getGeneratedKeys()) {
                if (r.next()) return r.getLong(1);
            }
            throw new SQLException("Generated key unavailable");
        }
    }

    private void update(String sql, Object... args) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            bind(ps, args);
            if (ps.executeUpdate() != 1) throw new SQLException("Expected one affected row");
        }
    }

    private long requireId(Long id) {
        if (id == null || id <= 0) throw new IllegalArgumentException("Invalid ID");
        return id;
    }

    private Medication first(List<Medication> list) {
        return list.isEmpty() ? null : list.get(0);
    }

    private Medication mapMedication(ResultSet r) throws SQLException {
        Medication m = new Medication();
        m.setMedicationId(r.getObject("medications_id", Long.class));
        m.setMedicationName(r.getString("name"));
        m.setActiveIngredient(r.getString("active_ingredient"));
        m.setForm(r.getString("form"));
        m.setStrength(r.getString("strength"));
        m.setClinicalContext(r.getString("clinical_context"));
        m.setClinicalPriority(r.getString("clinical_priority"));
        m.setObservedAt(r.getObject("observed_at", LocalDateTime.class));
        m.setClinicalFindings(r.getString("clinical_findings"));
        m.setClinicalAssessment(r.getString("clinical_assessment"));
        m.setClinicalRecommendations(r.getString("clinical_recommendations"));
        m.setFollowupRequired(r.getObject("followup_required", Boolean.class));
        m.setFollowupAt(r.getObject("followup_at", LocalDateTime.class));
        m.setClinicalReviewStatus(r.getString("clinical_review_status"));
        m.setClinicalSource(r.getString("clinical_source"));
        m.setRecordReference(r.getString("record_reference"));
        m.setRecordSource(r.getString("record_source"));
        m.setRecordedByUserId(r.getObject("recorded_by_user_id", Long.class));
        m.setVerifiedByUserId(r.getObject("verified_by_user_id", Long.class));
        m.setVerifiedAt(r.getObject("verified_at", LocalDateTime.class));
        m.setReviewDueAt(r.getObject("review_due_at", LocalDateTime.class));
        m.setCreatedAt(r.getObject("created_at", LocalDateTime.class));
        m.setUpdatedAt(r.getObject("updated_at", LocalDateTime.class));
        return m;
    }

    public List<Medication> getAllMedications() throws SQLException {
        return query("SELECT medications_id, name, active_ingredient, form, strength, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medications ORDER BY medications_id", this::mapMedication);
    }

    public Medication getMedicationById(long id) throws SQLException {
        return first(query("SELECT medications_id, name, active_ingredient, form, strength, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medications WHERE medications_id = ?", this::mapMedication, requireId(id)));
    }

    public long addMedication(Medication m) throws SQLException {
        long id = insert("INSERT INTO medications (name, active_ingredient, form, strength, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, review_due_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", m.getMedicationName(), m.getActiveIngredient(), m.getForm(), m.getStrength(), m.getClinicalContext(), m.getClinicalPriority(), m.getObservedAt(), m.getClinicalFindings(), m.getClinicalAssessment(), m.getClinicalRecommendations(), m.getFollowupRequired(), m.getFollowupAt(), m.getClinicalReviewStatus(), m.getClinicalSource(), m.getRecordReference(), m.getRecordSource(), m.getRecordedByUserId(), m.getReviewDueAt());
        m.setMedicationId(id);
        return id;
    }

    public void updateMedication(Medication m) throws SQLException {
        update("UPDATE medications SET name = ?, active_ingredient = ?, form = ?, strength = ?, clinical_context = ?, clinical_priority = ?, observed_at = ?, clinical_findings = ?, clinical_assessment = ?, clinical_recommendations = ?, followup_required = ?, followup_at = ?, clinical_review_status = ?, clinical_source = ?, record_reference = ?, record_source = ?, recorded_by_user_id = ?, review_due_at = ? WHERE medications_id = ?", m.getMedicationName(), m.getActiveIngredient(), m.getForm(), m.getStrength(), m.getClinicalContext(), m.getClinicalPriority(), m.getObservedAt(), m.getClinicalFindings(), m.getClinicalAssessment(), m.getClinicalRecommendations(), m.getFollowupRequired(), m.getFollowupAt(), m.getClinicalReviewStatus(), m.getClinicalSource(), m.getRecordReference(), m.getRecordSource(), m.getRecordedByUserId(), m.getReviewDueAt(), requireId(m.getMedicationId()));
    }

    public void deleteMedication(long id) throws SQLException {
        update("DELETE FROM medications WHERE medications_id = ?", requireId(id));
    }

    public void verifyMedication(long id, long userId) throws SQLException {
        update("UPDATE medications SET verified_by_user_id = ?, verified_at = CURRENT_TIMESTAMP WHERE medications_id = ?", requireId(userId), requireId(id));
    }

    private Medication mapMedicationSchedule(ResultSet r) throws SQLException {
        Medication m = new Medication();
        m.setMedicationScheduleId(r.getObject("medication_schedules_id", Long.class));
        m.setScheduledAt(r.getObject("scheduled_at", LocalDateTime.class));
        m.setScheduledDoseAmount(r.getBigDecimal("dose_amount"));
        m.setDoseUnit(r.getString("dose_unit"));
        m.setAnimalId(r.getObject("animal_id", Long.class));
        m.setPrescriptionItemId(r.getObject("prescription_item_id", Long.class));
        m.setOrganizationId(r.getObject("organization_id", Long.class));
        m.setClinicalContext(r.getString("clinical_context"));
        m.setClinicalPriority(r.getString("clinical_priority"));
        m.setObservedAt(r.getObject("observed_at", LocalDateTime.class));
        m.setClinicalFindings(r.getString("clinical_findings"));
        m.setClinicalAssessment(r.getString("clinical_assessment"));
        m.setClinicalRecommendations(r.getString("clinical_recommendations"));
        m.setFollowupRequired(r.getObject("followup_required", Boolean.class));
        m.setFollowupAt(r.getObject("followup_at", LocalDateTime.class));
        m.setClinicalReviewStatus(r.getString("clinical_review_status"));
        m.setClinicalSource(r.getString("clinical_source"));
        m.setRecordReference(r.getString("record_reference"));
        m.setRecordSource(r.getString("record_source"));
        m.setRecordedByUserId(r.getObject("recorded_by_user_id", Long.class));
        m.setVerifiedByUserId(r.getObject("verified_by_user_id", Long.class));
        m.setVerifiedAt(r.getObject("verified_at", LocalDateTime.class));
        m.setReviewDueAt(r.getObject("review_due_at", LocalDateTime.class));
        m.setCreatedAt(r.getObject("created_at", LocalDateTime.class));
        m.setUpdatedAt(r.getObject("updated_at", LocalDateTime.class));
        return m;
    }

    public List<Medication> getAllMedicationSchedules() throws SQLException {
        return query("SELECT medication_schedules_id, scheduled_at, dose_amount, dose_unit, animal_id, prescription_item_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_schedules ORDER BY medication_schedules_id", this::mapMedicationSchedule);
    }

    public Medication getMedicationScheduleById(long id) throws SQLException {
        return first(query("SELECT medication_schedules_id, scheduled_at, dose_amount, dose_unit, animal_id, prescription_item_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_schedules WHERE medication_schedules_id = ?", this::mapMedicationSchedule, requireId(id)));
    }

    public List<Medication> getMedicationSchedulesByAnimal(long value) throws SQLException {
        return query("SELECT medication_schedules_id, scheduled_at, dose_amount, dose_unit, animal_id, prescription_item_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_schedules WHERE animal_id = ? ORDER BY medication_schedules_id", this::mapMedicationSchedule, requireId(value));
    }

    public List<Medication> getMedicationSchedulesByPrescriptionItem(long value) throws SQLException {
        return query("SELECT medication_schedules_id, scheduled_at, dose_amount, dose_unit, animal_id, prescription_item_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_schedules WHERE prescription_item_id = ? ORDER BY medication_schedules_id", this::mapMedicationSchedule, requireId(value));
    }

    public List<Medication> getMedicationSchedulesByOrganization(long value) throws SQLException {
        return query("SELECT medication_schedules_id, scheduled_at, dose_amount, dose_unit, animal_id, prescription_item_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_schedules WHERE organization_id = ? ORDER BY medication_schedules_id", this::mapMedicationSchedule, requireId(value));
    }

    public long scheduleMedication(Medication m) throws SQLException {
        long id = insert("INSERT INTO medication_schedules (scheduled_at, dose_amount, dose_unit, animal_id, prescription_item_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, review_due_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", m.getScheduledAt(), m.getScheduledDoseAmount(), m.getDoseUnit(), m.getAnimalId(), m.getPrescriptionItemId(), m.getOrganizationId(), m.getClinicalContext(), m.getClinicalPriority(), m.getObservedAt(), m.getClinicalFindings(), m.getClinicalAssessment(), m.getClinicalRecommendations(), m.getFollowupRequired(), m.getFollowupAt(), m.getClinicalReviewStatus(), m.getClinicalSource(), m.getRecordReference(), m.getRecordSource(), m.getRecordedByUserId(), m.getReviewDueAt());
        m.setMedicationScheduleId(id);
        return id;
    }

    public void updateMedicationSchedule(Medication m) throws SQLException {
        update("UPDATE medication_schedules SET scheduled_at = ?, dose_amount = ?, dose_unit = ?, animal_id = ?, prescription_item_id = ?, organization_id = ?, clinical_context = ?, clinical_priority = ?, observed_at = ?, clinical_findings = ?, clinical_assessment = ?, clinical_recommendations = ?, followup_required = ?, followup_at = ?, clinical_review_status = ?, clinical_source = ?, record_reference = ?, record_source = ?, recorded_by_user_id = ?, review_due_at = ? WHERE medication_schedules_id = ?", m.getScheduledAt(), m.getScheduledDoseAmount(), m.getDoseUnit(), m.getAnimalId(), m.getPrescriptionItemId(), m.getOrganizationId(), m.getClinicalContext(), m.getClinicalPriority(), m.getObservedAt(), m.getClinicalFindings(), m.getClinicalAssessment(), m.getClinicalRecommendations(), m.getFollowupRequired(), m.getFollowupAt(), m.getClinicalReviewStatus(), m.getClinicalSource(), m.getRecordReference(), m.getRecordSource(), m.getRecordedByUserId(), m.getReviewDueAt(), requireId(m.getMedicationScheduleId()));
    }

    public void deleteMedicationSchedule(long id) throws SQLException {
        update("DELETE FROM medication_schedules WHERE medication_schedules_id = ?", requireId(id));
    }

    public void verifyMedicationSchedule(long id, long userId) throws SQLException {
        update("UPDATE medication_schedules SET verified_by_user_id = ?, verified_at = CURRENT_TIMESTAMP WHERE medication_schedules_id = ?", requireId(userId), requireId(id));
    }

    private Medication mapAdministration(ResultSet r) throws SQLException {
        Medication m = new Medication();
        m.setMedicationAdministrationId(r.getObject("medication_administrations_id", Long.class));
        m.setAdministeredAt(r.getObject("administered_at", LocalDateTime.class));
        m.setAdministeredDoseAmount(r.getBigDecimal("dose_amount"));
        m.setAdministrationOutcome(r.getString("outcome"));
        m.setNotes(r.getString("notes"));
        m.setAnimalId(r.getObject("animal_id", Long.class));
        m.setMedicationScheduleId(r.getObject("medication_schedule_id", Long.class));
        m.setOrganizationId(r.getObject("organization_id", Long.class));
        m.setClinicalContext(r.getString("clinical_context"));
        m.setClinicalPriority(r.getString("clinical_priority"));
        m.setObservedAt(r.getObject("observed_at", LocalDateTime.class));
        m.setClinicalFindings(r.getString("clinical_findings"));
        m.setClinicalAssessment(r.getString("clinical_assessment"));
        m.setClinicalRecommendations(r.getString("clinical_recommendations"));
        m.setFollowupRequired(r.getObject("followup_required", Boolean.class));
        m.setFollowupAt(r.getObject("followup_at", LocalDateTime.class));
        m.setClinicalReviewStatus(r.getString("clinical_review_status"));
        m.setClinicalSource(r.getString("clinical_source"));
        m.setRecordReference(r.getString("record_reference"));
        m.setRecordSource(r.getString("record_source"));
        m.setRecordedByUserId(r.getObject("recorded_by_user_id", Long.class));
        m.setVerifiedByUserId(r.getObject("verified_by_user_id", Long.class));
        m.setVerifiedAt(r.getObject("verified_at", LocalDateTime.class));
        m.setReviewDueAt(r.getObject("review_due_at", LocalDateTime.class));
        m.setCreatedAt(r.getObject("created_at", LocalDateTime.class));
        m.setUpdatedAt(r.getObject("updated_at", LocalDateTime.class));
        return m;
    }

    public List<Medication> getAllAdministrations() throws SQLException {
        return query("SELECT medication_administrations_id, administered_at, dose_amount, outcome, notes, animal_id, medication_schedule_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_administrations ORDER BY medication_administrations_id", this::mapAdministration);
    }

    public Medication getAdministrationById(long id) throws SQLException {
        return first(query("SELECT medication_administrations_id, administered_at, dose_amount, outcome, notes, animal_id, medication_schedule_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_administrations WHERE medication_administrations_id = ?", this::mapAdministration, requireId(id)));
    }

    public List<Medication> getAdministrationsByOutcome(String value) throws SQLException {
        return query("SELECT medication_administrations_id, administered_at, dose_amount, outcome, notes, animal_id, medication_schedule_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_administrations WHERE outcome = ? ORDER BY medication_administrations_id", this::mapAdministration, value);
    }

    public List<Medication> getAdministrationsByAnimal(long value) throws SQLException {
        return query("SELECT medication_administrations_id, administered_at, dose_amount, outcome, notes, animal_id, medication_schedule_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_administrations WHERE animal_id = ? ORDER BY medication_administrations_id", this::mapAdministration, requireId(value));
    }

    public List<Medication> getAdministrationsByMedicationSchedule(long value) throws SQLException {
        return query("SELECT medication_administrations_id, administered_at, dose_amount, outcome, notes, animal_id, medication_schedule_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_administrations WHERE medication_schedule_id = ? ORDER BY medication_administrations_id", this::mapAdministration, requireId(value));
    }

    public List<Medication> getAdministrationsByOrganization(long value) throws SQLException {
        return query("SELECT medication_administrations_id, administered_at, dose_amount, outcome, notes, animal_id, medication_schedule_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_administrations WHERE organization_id = ? ORDER BY medication_administrations_id", this::mapAdministration, requireId(value));
    }

    public long recordAdministration(Medication m) throws SQLException {
        long id = insert("INSERT INTO medication_administrations (administered_at, dose_amount, outcome, notes, animal_id, medication_schedule_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, review_due_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", m.getAdministeredAt(), m.getAdministeredDoseAmount(), m.getAdministrationOutcome(), m.getNotes(), m.getAnimalId(), m.getMedicationScheduleId(), m.getOrganizationId(), m.getClinicalContext(), m.getClinicalPriority(), m.getObservedAt(), m.getClinicalFindings(), m.getClinicalAssessment(), m.getClinicalRecommendations(), m.getFollowupRequired(), m.getFollowupAt(), m.getClinicalReviewStatus(), m.getClinicalSource(), m.getRecordReference(), m.getRecordSource(), m.getRecordedByUserId(), m.getReviewDueAt());
        m.setMedicationAdministrationId(id);
        return id;
    }

    public void updateAdministration(Medication m) throws SQLException {
        update("UPDATE medication_administrations SET administered_at = ?, dose_amount = ?, outcome = ?, notes = ?, animal_id = ?, medication_schedule_id = ?, organization_id = ?, clinical_context = ?, clinical_priority = ?, observed_at = ?, clinical_findings = ?, clinical_assessment = ?, clinical_recommendations = ?, followup_required = ?, followup_at = ?, clinical_review_status = ?, clinical_source = ?, record_reference = ?, record_source = ?, recorded_by_user_id = ?, review_due_at = ? WHERE medication_administrations_id = ?", m.getAdministeredAt(), m.getAdministeredDoseAmount(), m.getAdministrationOutcome(), m.getNotes(), m.getAnimalId(), m.getMedicationScheduleId(), m.getOrganizationId(), m.getClinicalContext(), m.getClinicalPriority(), m.getObservedAt(), m.getClinicalFindings(), m.getClinicalAssessment(), m.getClinicalRecommendations(), m.getFollowupRequired(), m.getFollowupAt(), m.getClinicalReviewStatus(), m.getClinicalSource(), m.getRecordReference(), m.getRecordSource(), m.getRecordedByUserId(), m.getReviewDueAt(), requireId(m.getMedicationAdministrationId()));
    }

    public void deleteAdministration(long id) throws SQLException {
        update("DELETE FROM medication_administrations WHERE medication_administrations_id = ?", requireId(id));
    }

    public void verifyAdministration(long id, long userId) throws SQLException {
        update("UPDATE medication_administrations SET verified_by_user_id = ?, verified_at = CURRENT_TIMESTAMP WHERE medication_administrations_id = ?", requireId(userId), requireId(id));
    }

    private Medication mapAdministrationDetails(ResultSet r) throws SQLException {
        Medication m = new Medication();
        m.setAdministrationDetailId(r.getObject("medication_administration_details_id", Long.class));
        m.setMedicationAdministrationId(r.getObject("administration_id", Long.class));
        m.setDosageUnitId(r.getObject("dosage_unit_id", Long.class));
        m.setAdministrationRouteId(r.getObject("route_id", Long.class));
        m.setActualDose(r.getBigDecimal("actual_dose"));
        m.setBatchNumber(r.getString("batch_number"));
        m.setAdministeredByName(r.getString("administered_by_name"));
        m.setMissedReason(r.getString("missed_reason"));
        m.setAdverseEventNotes(r.getString("adverse_event_notes"));
        m.setClinicalContext(r.getString("clinical_context"));
        m.setClinicalPriority(r.getString("clinical_priority"));
        m.setObservedAt(r.getObject("observed_at", LocalDateTime.class));
        m.setClinicalFindings(r.getString("clinical_findings"));
        m.setClinicalAssessment(r.getString("clinical_assessment"));
        m.setClinicalRecommendations(r.getString("clinical_recommendations"));
        m.setFollowupRequired(r.getObject("followup_required", Boolean.class));
        m.setFollowupAt(r.getObject("followup_at", LocalDateTime.class));
        m.setClinicalReviewStatus(r.getString("clinical_review_status"));
        m.setClinicalSource(r.getString("clinical_source"));
        m.setRecordReference(r.getString("record_reference"));
        m.setRecordSource(r.getString("record_source"));
        m.setRecordedByUserId(r.getObject("recorded_by_user_id", Long.class));
        m.setVerifiedByUserId(r.getObject("verified_by_user_id", Long.class));
        m.setVerifiedAt(r.getObject("verified_at", LocalDateTime.class));
        m.setReviewDueAt(r.getObject("review_due_at", LocalDateTime.class));
        m.setCreatedAt(r.getObject("created_at", LocalDateTime.class));
        m.setUpdatedAt(r.getObject("updated_at", LocalDateTime.class));
        return m;
    }

    public List<Medication> getAllAdministrationDetails() throws SQLException {
        return query("SELECT medication_administration_details_id, administration_id, dosage_unit_id, route_id, actual_dose, batch_number, administered_by_name, missed_reason, adverse_event_notes, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_administration_details ORDER BY medication_administration_details_id", this::mapAdministrationDetails);
    }

    public Medication getAdministrationDetailsById(long id) throws SQLException {
        return first(query("SELECT medication_administration_details_id, administration_id, dosage_unit_id, route_id, actual_dose, batch_number, administered_by_name, missed_reason, adverse_event_notes, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_administration_details WHERE medication_administration_details_id = ?", this::mapAdministrationDetails, requireId(id)));
    }

    public List<Medication> getAdministrationDetails(long value) throws SQLException {
        return query("SELECT medication_administration_details_id, administration_id, dosage_unit_id, route_id, actual_dose, batch_number, administered_by_name, missed_reason, adverse_event_notes, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_administration_details WHERE administration_id = ? ORDER BY medication_administration_details_id", this::mapAdministrationDetails, requireId(value));
    }

    public long recordAdministrationDetails(Medication m) throws SQLException {
        long id = insert("INSERT INTO medication_administration_details (administration_id, dosage_unit_id, route_id, actual_dose, batch_number, administered_by_name, missed_reason, adverse_event_notes, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, review_due_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", m.getMedicationAdministrationId(), m.getDosageUnitId(), m.getAdministrationRouteId(), m.getActualDose(), m.getBatchNumber(), m.getAdministeredByName(), m.getMissedReason(), m.getAdverseEventNotes(), m.getClinicalContext(), m.getClinicalPriority(), m.getObservedAt(), m.getClinicalFindings(), m.getClinicalAssessment(), m.getClinicalRecommendations(), m.getFollowupRequired(), m.getFollowupAt(), m.getClinicalReviewStatus(), m.getClinicalSource(), m.getRecordReference(), m.getRecordSource(), m.getRecordedByUserId(), m.getReviewDueAt());
        m.setAdministrationDetailId(id);
        return id;
    }

    public void updateAdministrationDetails(Medication m) throws SQLException {
        update("UPDATE medication_administration_details SET administration_id = ?, dosage_unit_id = ?, route_id = ?, actual_dose = ?, batch_number = ?, administered_by_name = ?, missed_reason = ?, adverse_event_notes = ?, clinical_context = ?, clinical_priority = ?, observed_at = ?, clinical_findings = ?, clinical_assessment = ?, clinical_recommendations = ?, followup_required = ?, followup_at = ?, clinical_review_status = ?, clinical_source = ?, record_reference = ?, record_source = ?, recorded_by_user_id = ?, review_due_at = ? WHERE medication_administration_details_id = ?", m.getMedicationAdministrationId(), m.getDosageUnitId(), m.getAdministrationRouteId(), m.getActualDose(), m.getBatchNumber(), m.getAdministeredByName(), m.getMissedReason(), m.getAdverseEventNotes(), m.getClinicalContext(), m.getClinicalPriority(), m.getObservedAt(), m.getClinicalFindings(), m.getClinicalAssessment(), m.getClinicalRecommendations(), m.getFollowupRequired(), m.getFollowupAt(), m.getClinicalReviewStatus(), m.getClinicalSource(), m.getRecordReference(), m.getRecordSource(), m.getRecordedByUserId(), m.getReviewDueAt(), requireId(m.getAdministrationDetailId()));
    }

    public void deleteAdministrationDetails(long id) throws SQLException {
        update("DELETE FROM medication_administration_details WHERE medication_administration_details_id = ?", requireId(id));
    }

    public void verifyAdministrationDetails(long id, long userId) throws SQLException {
        update("UPDATE medication_administration_details SET verified_by_user_id = ?, verified_at = CURRENT_TIMESTAMP WHERE medication_administration_details_id = ?", requireId(userId), requireId(id));
    }

    private Medication mapPrescriptionItem(ResultSet r) throws SQLException {
        Medication m = new Medication();
        m.setPrescriptionItemId(r.getObject("prescription_items_id", Long.class));
        m.setPrescribedDoseAmount(r.getBigDecimal("dose_amount"));
        m.setPrescribedDoseUnit(r.getString("dose_unit"));
        m.setFrequency(r.getString("frequency_text"));
        m.setRoute(r.getString("route"));
        m.setStartDate(r.getObject("start_date", LocalDate.class));
        m.setEndDate(r.getObject("end_date", LocalDate.class));
        m.setPrescriptionId(r.getObject("prescription_id", Long.class));
        m.setMedicationId(r.getObject("medication_id", Long.class));
        m.setOrganizationId(r.getObject("organization_id", Long.class));
        m.setClinicalContext(r.getString("clinical_context"));
        m.setClinicalPriority(r.getString("clinical_priority"));
        m.setObservedAt(r.getObject("observed_at", LocalDateTime.class));
        m.setClinicalFindings(r.getString("clinical_findings"));
        m.setClinicalAssessment(r.getString("clinical_assessment"));
        m.setClinicalRecommendations(r.getString("clinical_recommendations"));
        m.setFollowupRequired(r.getObject("followup_required", Boolean.class));
        m.setFollowupAt(r.getObject("followup_at", LocalDateTime.class));
        m.setClinicalReviewStatus(r.getString("clinical_review_status"));
        m.setClinicalSource(r.getString("clinical_source"));
        m.setRecordReference(r.getString("record_reference"));
        m.setRecordSource(r.getString("record_source"));
        m.setRecordedByUserId(r.getObject("recorded_by_user_id", Long.class));
        m.setVerifiedByUserId(r.getObject("verified_by_user_id", Long.class));
        m.setVerifiedAt(r.getObject("verified_at", LocalDateTime.class));
        m.setReviewDueAt(r.getObject("review_due_at", LocalDateTime.class));
        m.setCreatedAt(r.getObject("created_at", LocalDateTime.class));
        m.setUpdatedAt(r.getObject("updated_at", LocalDateTime.class));
        return m;
    }

    public List<Medication> getAllPrescriptionItems() throws SQLException {
        return query("SELECT prescription_items_id, dose_amount, dose_unit, frequency_text, route, start_date, end_date, prescription_id, medication_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM prescription_items ORDER BY prescription_items_id", this::mapPrescriptionItem);
    }

    public Medication getPrescriptionItemById(long id) throws SQLException {
        return first(query("SELECT prescription_items_id, dose_amount, dose_unit, frequency_text, route, start_date, end_date, prescription_id, medication_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM prescription_items WHERE prescription_items_id = ?", this::mapPrescriptionItem, requireId(id)));
    }

    public List<Medication> getPrescriptionItemsByPrescription(long value) throws SQLException {
        return query("SELECT prescription_items_id, dose_amount, dose_unit, frequency_text, route, start_date, end_date, prescription_id, medication_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM prescription_items WHERE prescription_id = ? ORDER BY prescription_items_id", this::mapPrescriptionItem, requireId(value));
    }

    public List<Medication> getPrescriptionItemsByMedication(long value) throws SQLException {
        return query("SELECT prescription_items_id, dose_amount, dose_unit, frequency_text, route, start_date, end_date, prescription_id, medication_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM prescription_items WHERE medication_id = ? ORDER BY prescription_items_id", this::mapPrescriptionItem, requireId(value));
    }

    public List<Medication> getPrescriptionItemsByOrganization(long value) throws SQLException {
        return query("SELECT prescription_items_id, dose_amount, dose_unit, frequency_text, route, start_date, end_date, prescription_id, medication_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM prescription_items WHERE organization_id = ? ORDER BY prescription_items_id", this::mapPrescriptionItem, requireId(value));
    }

    public long createPrescriptionItem(Medication m) throws SQLException {
        long id = insert("INSERT INTO prescription_items (dose_amount, dose_unit, frequency_text, route, start_date, end_date, prescription_id, medication_id, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, review_due_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", m.getPrescribedDoseAmount(), m.getPrescribedDoseUnit(), m.getFrequency(), m.getRoute(), m.getStartDate(), m.getEndDate(), m.getPrescriptionId(), m.getMedicationId(), m.getOrganizationId(), m.getClinicalContext(), m.getClinicalPriority(), m.getObservedAt(), m.getClinicalFindings(), m.getClinicalAssessment(), m.getClinicalRecommendations(), m.getFollowupRequired(), m.getFollowupAt(), m.getClinicalReviewStatus(), m.getClinicalSource(), m.getRecordReference(), m.getRecordSource(), m.getRecordedByUserId(), m.getReviewDueAt());
        m.setPrescriptionItemId(id);
        return id;
    }

    public void updatePrescriptionItem(Medication m) throws SQLException {
        update("UPDATE prescription_items SET dose_amount = ?, dose_unit = ?, frequency_text = ?, route = ?, start_date = ?, end_date = ?, prescription_id = ?, medication_id = ?, organization_id = ?, clinical_context = ?, clinical_priority = ?, observed_at = ?, clinical_findings = ?, clinical_assessment = ?, clinical_recommendations = ?, followup_required = ?, followup_at = ?, clinical_review_status = ?, clinical_source = ?, record_reference = ?, record_source = ?, recorded_by_user_id = ?, review_due_at = ? WHERE prescription_items_id = ?", m.getPrescribedDoseAmount(), m.getPrescribedDoseUnit(), m.getFrequency(), m.getRoute(), m.getStartDate(), m.getEndDate(), m.getPrescriptionId(), m.getMedicationId(), m.getOrganizationId(), m.getClinicalContext(), m.getClinicalPriority(), m.getObservedAt(), m.getClinicalFindings(), m.getClinicalAssessment(), m.getClinicalRecommendations(), m.getFollowupRequired(), m.getFollowupAt(), m.getClinicalReviewStatus(), m.getClinicalSource(), m.getRecordReference(), m.getRecordSource(), m.getRecordedByUserId(), m.getReviewDueAt(), requireId(m.getPrescriptionItemId()));
    }

    public void deletePrescriptionItem(long id) throws SQLException {
        update("DELETE FROM prescription_items WHERE prescription_items_id = ?", requireId(id));
    }

    public void verifyPrescriptionItem(long id, long userId) throws SQLException {
        update("UPDATE prescription_items SET verified_by_user_id = ?, verified_at = CURRENT_TIMESTAMP WHERE prescription_items_id = ?", requireId(userId), requireId(id));
    }

    private Medication mapDosageUnit(ResultSet r) throws SQLException {
        Medication m = new Medication();
        m.setDosageUnitId(r.getObject("medication_dosage_units_id", Long.class));
        m.setDosageUnitCode(r.getString("code"));
        m.setDosageUnitLabel(r.getString("label"));
        m.setDosageDimension(r.getString("dimension"));
        m.setClinicalContext(r.getString("clinical_context"));
        m.setClinicalPriority(r.getString("clinical_priority"));
        m.setObservedAt(r.getObject("observed_at", LocalDateTime.class));
        m.setClinicalFindings(r.getString("clinical_findings"));
        m.setClinicalAssessment(r.getString("clinical_assessment"));
        m.setClinicalRecommendations(r.getString("clinical_recommendations"));
        m.setFollowupRequired(r.getObject("followup_required", Boolean.class));
        m.setFollowupAt(r.getObject("followup_at", LocalDateTime.class));
        m.setClinicalReviewStatus(r.getString("clinical_review_status"));
        m.setClinicalSource(r.getString("clinical_source"));
        m.setRecordReference(r.getString("record_reference"));
        m.setRecordSource(r.getString("record_source"));
        m.setRecordedByUserId(r.getObject("recorded_by_user_id", Long.class));
        m.setVerifiedByUserId(r.getObject("verified_by_user_id", Long.class));
        m.setVerifiedAt(r.getObject("verified_at", LocalDateTime.class));
        m.setReviewDueAt(r.getObject("review_due_at", LocalDateTime.class));
        m.setCreatedAt(r.getObject("created_at", LocalDateTime.class));
        m.setUpdatedAt(r.getObject("updated_at", LocalDateTime.class));
        return m;
    }

    public List<Medication> getAllDosageUnits() throws SQLException {
        return query("SELECT medication_dosage_units_id, code, label, dimension, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_dosage_units ORDER BY medication_dosage_units_id", this::mapDosageUnit);
    }

    public Medication getDosageUnitById(long id) throws SQLException {
        return first(query("SELECT medication_dosage_units_id, code, label, dimension, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_dosage_units WHERE medication_dosage_units_id = ?", this::mapDosageUnit, requireId(id)));
    }

    public List<Medication> getDosageUnitsByCode(String value) throws SQLException {
        return query("SELECT medication_dosage_units_id, code, label, dimension, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_dosage_units WHERE code = ? ORDER BY medication_dosage_units_id", this::mapDosageUnit, value);
    }

    public List<Medication> getDosageUnitsByDimension(String value) throws SQLException {
        return query("SELECT medication_dosage_units_id, code, label, dimension, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_dosage_units WHERE dimension = ? ORDER BY medication_dosage_units_id", this::mapDosageUnit, value);
    }

    public long createDosageUnit(Medication m) throws SQLException {
        long id = insert("INSERT INTO medication_dosage_units (code, label, dimension, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, review_due_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", m.getDosageUnitCode(), m.getDosageUnitLabel(), m.getDosageDimension(), m.getClinicalContext(), m.getClinicalPriority(), m.getObservedAt(), m.getClinicalFindings(), m.getClinicalAssessment(), m.getClinicalRecommendations(), m.getFollowupRequired(), m.getFollowupAt(), m.getClinicalReviewStatus(), m.getClinicalSource(), m.getRecordReference(), m.getRecordSource(), m.getRecordedByUserId(), m.getReviewDueAt());
        m.setDosageUnitId(id);
        return id;
    }

    public void updateDosageUnit(Medication m) throws SQLException {
        update("UPDATE medication_dosage_units SET code = ?, label = ?, dimension = ?, clinical_context = ?, clinical_priority = ?, observed_at = ?, clinical_findings = ?, clinical_assessment = ?, clinical_recommendations = ?, followup_required = ?, followup_at = ?, clinical_review_status = ?, clinical_source = ?, record_reference = ?, record_source = ?, recorded_by_user_id = ?, review_due_at = ? WHERE medication_dosage_units_id = ?", m.getDosageUnitCode(), m.getDosageUnitLabel(), m.getDosageDimension(), m.getClinicalContext(), m.getClinicalPriority(), m.getObservedAt(), m.getClinicalFindings(), m.getClinicalAssessment(), m.getClinicalRecommendations(), m.getFollowupRequired(), m.getFollowupAt(), m.getClinicalReviewStatus(), m.getClinicalSource(), m.getRecordReference(), m.getRecordSource(), m.getRecordedByUserId(), m.getReviewDueAt(), requireId(m.getDosageUnitId()));
    }

    public void deleteDosageUnit(long id) throws SQLException {
        update("DELETE FROM medication_dosage_units WHERE medication_dosage_units_id = ?", requireId(id));
    }

    public void verifyDosageUnit(long id, long userId) throws SQLException {
        update("UPDATE medication_dosage_units SET verified_by_user_id = ?, verified_at = CURRENT_TIMESTAMP WHERE medication_dosage_units_id = ?", requireId(userId), requireId(id));
    }

    private Medication mapAdministrationRoute(ResultSet r) throws SQLException {
        Medication m = new Medication();
        m.setAdministrationRouteId(r.getObject("medication_administration_routes_id", Long.class));
        m.setRouteCode(r.getString("code"));
        m.setRouteLabel(r.getString("label"));
        m.setClinicalContext(r.getString("clinical_context"));
        m.setClinicalPriority(r.getString("clinical_priority"));
        m.setObservedAt(r.getObject("observed_at", LocalDateTime.class));
        m.setClinicalFindings(r.getString("clinical_findings"));
        m.setClinicalAssessment(r.getString("clinical_assessment"));
        m.setClinicalRecommendations(r.getString("clinical_recommendations"));
        m.setFollowupRequired(r.getObject("followup_required", Boolean.class));
        m.setFollowupAt(r.getObject("followup_at", LocalDateTime.class));
        m.setClinicalReviewStatus(r.getString("clinical_review_status"));
        m.setClinicalSource(r.getString("clinical_source"));
        m.setRecordReference(r.getString("record_reference"));
        m.setRecordSource(r.getString("record_source"));
        m.setRecordedByUserId(r.getObject("recorded_by_user_id", Long.class));
        m.setVerifiedByUserId(r.getObject("verified_by_user_id", Long.class));
        m.setVerifiedAt(r.getObject("verified_at", LocalDateTime.class));
        m.setReviewDueAt(r.getObject("review_due_at", LocalDateTime.class));
        m.setCreatedAt(r.getObject("created_at", LocalDateTime.class));
        m.setUpdatedAt(r.getObject("updated_at", LocalDateTime.class));
        return m;
    }

    public List<Medication> getAllAdministrationRoutes() throws SQLException {
        return query("SELECT medication_administration_routes_id, code, label, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_administration_routes ORDER BY medication_administration_routes_id", this::mapAdministrationRoute);
    }

    public Medication getAdministrationRouteById(long id) throws SQLException {
        return first(query("SELECT medication_administration_routes_id, code, label, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_administration_routes WHERE medication_administration_routes_id = ?", this::mapAdministrationRoute, requireId(id)));
    }

    public List<Medication> getAdministrationRoutesByCode(String value) throws SQLException {
        return query("SELECT medication_administration_routes_id, code, label, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at, created_at, updated_at FROM medication_administration_routes WHERE code = ? ORDER BY medication_administration_routes_id", this::mapAdministrationRoute, value);
    }

    public long createAdministrationRoute(Medication m) throws SQLException {
        long id = insert("INSERT INTO medication_administration_routes (code, label, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, recorded_by_user_id, review_due_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", m.getRouteCode(), m.getRouteLabel(), m.getClinicalContext(), m.getClinicalPriority(), m.getObservedAt(), m.getClinicalFindings(), m.getClinicalAssessment(), m.getClinicalRecommendations(), m.getFollowupRequired(), m.getFollowupAt(), m.getClinicalReviewStatus(), m.getClinicalSource(), m.getRecordReference(), m.getRecordSource(), m.getRecordedByUserId(), m.getReviewDueAt());
        m.setAdministrationRouteId(id);
        return id;
    }

    public void updateAdministrationRoute(Medication m) throws SQLException {
        update("UPDATE medication_administration_routes SET code = ?, label = ?, clinical_context = ?, clinical_priority = ?, observed_at = ?, clinical_findings = ?, clinical_assessment = ?, clinical_recommendations = ?, followup_required = ?, followup_at = ?, clinical_review_status = ?, clinical_source = ?, record_reference = ?, record_source = ?, recorded_by_user_id = ?, review_due_at = ? WHERE medication_administration_routes_id = ?", m.getRouteCode(), m.getRouteLabel(), m.getClinicalContext(), m.getClinicalPriority(), m.getObservedAt(), m.getClinicalFindings(), m.getClinicalAssessment(), m.getClinicalRecommendations(), m.getFollowupRequired(), m.getFollowupAt(), m.getClinicalReviewStatus(), m.getClinicalSource(), m.getRecordReference(), m.getRecordSource(), m.getRecordedByUserId(), m.getReviewDueAt(), requireId(m.getAdministrationRouteId()));
    }

    public void deleteAdministrationRoute(long id) throws SQLException {
        update("DELETE FROM medication_administration_routes WHERE medication_administration_routes_id = ?", requireId(id));
    }

    public void verifyAdministrationRoute(long id, long userId) throws SQLException {
        update("UPDATE medication_administration_routes SET verified_by_user_id = ?, verified_at = CURRENT_TIMESTAMP WHERE medication_administration_routes_id = ?", requireId(userId), requireId(id));
    }

    public boolean hasAdministrationRecord(long id) throws SQLException {
        return getAdministrationById(id) != null;
    }

    @FunctionalInterface
    private interface Mapper {
        Medication map(ResultSet r) throws SQLException;
    }
}
