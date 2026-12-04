package DbEntitiesConnection;

import Model.Health.Treatment;
import Util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TreatmentDAO {
    private static final String COLUMNS = "name, description, status, organization_id, clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment, clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, record_source, review_due_at";

    public void testConnection() throws SQLException {
        try (Connection c = DatabaseConnection.getConnection()) {
            System.out.println("Connection successful");
        }
    }

    private String select(Kind k) {
        return k == Kind.PROGRESS ? "SELECT t.*, p.animal_id AS animal_id FROM treatment_progress t LEFT JOIN treatment_plans p ON t.treatment_plan_id = p.treatment_plans_id" : "SELECT t.* FROM " + k.table + " t";
    }

    private List<Treatment> query(Kind k, String where, Object... args) throws SQLException {
        List<Treatment> rows = new ArrayList<>();
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement s = c.prepareStatement(select(k) + " " + where + " ORDER BY t." + k.pk)) {
            bind(s, args);
            try (ResultSet r = s.executeQuery()) {
                while (r.next()) rows.add(map(k, r));
            }
        }
        return rows;
    }

    private Treatment map(Kind k, ResultSet r) throws SQLException {
        Treatment t = new Treatment();
        t.setTreatmentType(k.name());
        switch (k) {
            case PLAN -> t.setTreatmentId(r.getLong(k.pk));
            case PROGRESS -> {
                t.setTreatmentProgressId(r.getLong(k.pk));
                t.setTreatmentPlanId(r.getObject("treatment_plan_id", Long.class));
            }
            case PARASITE -> t.setParasiteTreatmentId(r.getLong(k.pk));
        }
        t.setAnimalId(r.getObject("animal_id", Long.class));
        t.setTreatmentName(r.getString("name"));
        t.setDescription(r.getString("description"));
        t.setStatus(r.getString("status"));
        t.setOrganizationId(r.getObject("organization_id", Long.class));
        t.setCreatedAt(r.getObject("created_at", LocalDateTime.class));
        t.setUpdatedAt(r.getObject("updated_at", LocalDateTime.class));
        t.setClinicalContext(r.getString("clinical_context"));
        t.setClinicalPriority(r.getString("clinical_priority"));
        t.setObservedAt(r.getObject("observed_at", LocalDateTime.class));
        t.setClinicalFindings(r.getString("clinical_findings"));
        t.setClinicalAssessment(r.getString("clinical_assessment"));
        t.setClinicalRecommendations(r.getString("clinical_recommendations"));
        t.setFollowupRequired(r.getObject("followup_required", Boolean.class));
        t.setFollowupAt(r.getObject("followup_at", LocalDateTime.class));
        t.setClinicalReviewStatus(r.getString("clinical_review_status"));
        t.setClinicalSource(r.getString("clinical_source"));
        t.setRecordReference(r.getString("record_reference"));
        t.setRecordSource(r.getString("record_source"));
        t.setRecordedByUserId(r.getObject("recorded_by_user_id", Long.class));
        t.setVerifiedByUserId(r.getObject("verified_by_user_id", Long.class));
        t.setVerifiedAt(r.getObject("verified_at", LocalDateTime.class));
        t.setReviewDueAt(r.getObject("review_due_at", LocalDateTime.class));
        return t;
    }

    private void bind(PreparedStatement s, Object... args) throws SQLException {
        for (int i = 0; i < args.length; i++) {
            if (args[i] instanceof LocalDateTime dt) s.setTimestamp(i + 1, Timestamp.valueOf(dt));
            else s.setObject(i + 1, args[i]);
        }
    }

    private long id(Long id) {
        if (id == null || id <= 0) throw new IllegalArgumentException("Invalid ID");
        return id;
    }

    private Treatment first(List<Treatment> rows) {
        return rows.isEmpty() ? null : rows.get(0);
    }

    private Object[] values(Kind k, Treatment t) {
        if (t == null) throw new IllegalArgumentException("Treatment required");
        Long fk = k == Kind.PROGRESS ? t.getTreatmentPlanId() : t.getAnimalId();
        if (fk != null) id(fk);
        return new Object[]{fk, t.getTreatmentName(), t.getDescription(), t.getStatus(), t.getOrganizationId(), t.getClinicalContext(), t.getClinicalPriority(), t.getObservedAt(), t.getClinicalFindings(), t.getClinicalAssessment(), t.getClinicalRecommendations(), t.getFollowupRequired(), t.getFollowupAt(), t.getClinicalReviewStatus(), t.getClinicalSource(), t.getRecordReference(), t.getRecordSource(), t.getReviewDueAt()};
    }

    private long insert(Kind k, Treatment t) throws SQLException {
        Object[] a = values(k, t);
        Object[] b = java.util.Arrays.copyOf(a, a.length + 1);
        b[a.length] = t.getRecordedByUserId();
        String sql = "INSERT INTO " + k.table + " (" + k.fk + ", " + COLUMNS + ", recorded_by_user_id) VALUES (" + String.join(", ", java.util.Collections.nCopies(b.length, "?")) + ")";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement s = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            bind(s, b);
            if (s.executeUpdate() != 1) throw new SQLException("Insert failed");
            try (ResultSet r = s.getGeneratedKeys()) {
                if (r.next()) {
                    long key = r.getLong(1);
                    switch (k) {
                        case PLAN -> t.setTreatmentId(key);
                        case PROGRESS -> t.setTreatmentProgressId(key);
                        case PARASITE -> t.setParasiteTreatmentId(key);
                    }
                    return key;
                }
            }
            throw new SQLException("Generated key unavailable");
        }
    }

    private boolean update(Kind k, Treatment t, Long key) throws SQLException {
        Object[] a = values(k, t);
        Object[] b = java.util.Arrays.copyOf(a, a.length + 1);
        b[a.length] = id(key);
        String sql = "UPDATE " + k.table + " SET " + k.fk + " = ?, " + COLUMNS.replace(", ", " = ?, ") + " = ? WHERE " + k.pk + " = ?";
        return write(sql, b) == 1;
    }

    private int write(String sql, Object... args) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement s = c.prepareStatement(sql)) {
            bind(s, args);
            return s.executeUpdate();
        }
    }

    private long count(Kind k, String where, Object... args) throws SQLException {
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement s = c.prepareStatement("SELECT COUNT(*) FROM " + k.table + " " + where)) {
            bind(s, args);
            try (ResultSet r = s.executeQuery()) {
                r.next();
                return r.getLong(1);
            }
        }
    }

    public List<Treatment> getAllTreatmentPlans() throws SQLException {
        return query(Kind.PLAN, "");
    }

    public Treatment getTreatmentPlanById(long key) throws SQLException {
        return first(query(Kind.PLAN, "WHERE t." + Kind.PLAN.pk + " = ?", id(key)));
    }

    public List<Treatment> getTreatmentPlansByAnimal(long animalId) throws SQLException {
        return query(Kind.PLAN, "WHERE " + (Kind.PLAN == Kind.PROGRESS ? "p.animal_id" : "t.animal_id") + " = ?", id(animalId));
    }

    public List<Treatment> getTreatmentPlansByStatus(String status) throws SQLException {
        return query(Kind.PLAN, "WHERE t.status = ?", status);
    }

    public List<Treatment> getTreatmentPlansByOrganization(long org) throws SQLException {
        return query(Kind.PLAN, "WHERE t.organization_id = ?", id(org));
    }

    public long countTreatmentPlans() throws SQLException {
        return count(Kind.PLAN, "");
    }

    public long createTreatmentPlan(Treatment t) throws SQLException {
        return insert(Kind.PLAN, t);
    }

    public boolean updateTreatmentPlan(Treatment t) throws SQLException {
        return update(Kind.PLAN, t, t.getTreatmentId());
    }

    public boolean deleteTreatmentPlan(long key) throws SQLException {
        return write("DELETE FROM " + Kind.PLAN.table + " WHERE " + Kind.PLAN.pk + " = ?", id(key)) == 1;
    }

    public List<Treatment> getAllTreatmentProgress() throws SQLException {
        return query(Kind.PROGRESS, "");
    }

    public Treatment getTreatmentProgressById(long key) throws SQLException {
        return first(query(Kind.PROGRESS, "WHERE t." + Kind.PROGRESS.pk + " = ?", id(key)));
    }

    public List<Treatment> getTreatmentProgressByAnimal(long animalId) throws SQLException {
        return query(Kind.PROGRESS, "WHERE " + (Kind.PROGRESS == Kind.PROGRESS ? "p.animal_id" : "t.animal_id") + " = ?", id(animalId));
    }

    public List<Treatment> getTreatmentProgressByStatus(String status) throws SQLException {
        return query(Kind.PROGRESS, "WHERE t.status = ?", status);
    }

    public List<Treatment> getTreatmentProgressByOrganization(long org) throws SQLException {
        return query(Kind.PROGRESS, "WHERE t.organization_id = ?", id(org));
    }

    public long countTreatmentProgress() throws SQLException {
        return count(Kind.PROGRESS, "");
    }

    public long recordTreatmentProgress(Treatment t) throws SQLException {
        return insert(Kind.PROGRESS, t);
    }

    public boolean updateTreatmentProgress(Treatment t) throws SQLException {
        return update(Kind.PROGRESS, t, t.getTreatmentProgressId());
    }

    public boolean deleteTreatmentProgress(long key) throws SQLException {
        return write("DELETE FROM " + Kind.PROGRESS.table + " WHERE " + Kind.PROGRESS.pk + " = ?", id(key)) == 1;
    }

    public List<Treatment> getAllParasiteTreatments() throws SQLException {
        return query(Kind.PARASITE, "");
    }

    public Treatment getParasiteTreatmentById(long key) throws SQLException {
        return first(query(Kind.PARASITE, "WHERE t." + Kind.PARASITE.pk + " = ?", id(key)));
    }

    public List<Treatment> getParasiteTreatmentsByAnimal(long animalId) throws SQLException {
        return query(Kind.PARASITE, "WHERE " + (Kind.PARASITE == Kind.PROGRESS ? "p.animal_id" : "t.animal_id") + " = ?", id(animalId));
    }

    public List<Treatment> getParasiteTreatmentsByStatus(String status) throws SQLException {
        return query(Kind.PARASITE, "WHERE t.status = ?", status);
    }

    public List<Treatment> getParasiteTreatmentsByOrganization(long org) throws SQLException {
        return query(Kind.PARASITE, "WHERE t.organization_id = ?", id(org));
    }

    public long countParasiteTreatments() throws SQLException {
        return count(Kind.PARASITE, "");
    }

    public long recordParasiteTreatment(Treatment t) throws SQLException {
        return insert(Kind.PARASITE, t);
    }

    public boolean updateParasiteTreatment(Treatment t) throws SQLException {
        return update(Kind.PARASITE, t, t.getParasiteTreatmentId());
    }

    public boolean deleteParasiteTreatment(long key) throws SQLException {
        return write("DELETE FROM " + Kind.PARASITE.table + " WHERE " + Kind.PARASITE.pk + " = ?", id(key)) == 1;
    }

    public List<Treatment> getTreatmentProgress(long planId) throws SQLException {
        return query(Kind.PROGRESS, "WHERE t.treatment_plan_id = ?", id(planId));
    }

    public List<Treatment> getTreatmentPlansRequiringFollowup() throws SQLException {
        return query(Kind.PLAN, "WHERE t.followup_required = TRUE");
    }

    public List<Treatment> getOverdueFollowups() throws SQLException {
        return query(Kind.PLAN, "WHERE t.followup_required = TRUE AND t.followup_at < CURRENT_TIMESTAMP");
    }

    public List<Treatment> getOverdueReviews() throws SQLException {
        return query(Kind.PLAN, "WHERE t.review_due_at < CURRENT_TIMESTAMP AND t.verified_at IS NULL");
    }

    public long recordTreatmentProgress(long planId, String description) throws SQLException {
        Treatment t = new Treatment();
        t.setTreatmentPlanId(id(planId));
        t.setDescription(description);
        return recordTreatmentProgress(t);
    }

    public boolean updateTreatmentProgress(long progressId, String description) throws SQLException {
        return write("UPDATE treatment_progress SET description = ? WHERE treatment_progress_id = ?", description, id(progressId)) == 1;
    }

    public long recordParasiteTreatment(long animalId, String description) throws SQLException {
        Treatment t = new Treatment();
        t.setAnimalId(id(animalId));
        t.setDescription(description);
        return recordParasiteTreatment(t);
    }

    private enum Kind {
        PLAN("treatment_plans", "treatment_plans_id", "animal_id"),
        PROGRESS("treatment_progress", "treatment_progress_id", "treatment_plan_id"),
        PARASITE("parasite_treatments", "parasite_treatments_id", "animal_id");
        final String table, pk, fk;

        Kind(String table, String pk, String fk) {
            this.table = table;
            this.pk = pk;
            this.fk = fk;
        }
    }
}
