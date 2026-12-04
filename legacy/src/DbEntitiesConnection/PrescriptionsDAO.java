package DbEntitiesConnection;

import Model.Health.Prescriptions;
import Util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PrescriptionsDAO {



    // IMPLEMENTED: Connection
    public void testConnection() throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection()) {
            System.out.println("Connection successful");
        }
    }

    // ===== SELECT =====
    public List<Prescriptions> getAllPrescriptions() throws SQLException {
        String sql = """
                SELECT prescriptions_id, prescribed_at, notes, animal_id,
                       organization_id, clinical_context, clinical_priority, observed_at,
                       clinical_findings, clinical_assessment, clinical_recommendations, followup_required,
                       followup_at, clinical_review_status, clinical_source, record_reference,
                       record_source, recorded_by_user_id, verified_by_user_id, verified_at,
                       review_due_at, created_at, updated_at
                FROM prescriptions
                ORDER BY prescriptions_id
                """;
        return executeQuery(sql);
    }

    public List<Prescriptions> getPrescriptionsByAnimal(long animalId) throws SQLException {
        String sql = """
                SELECT prescriptions_id, prescribed_at, notes, animal_id,
                       organization_id, clinical_context, clinical_priority, observed_at,
                       clinical_findings, clinical_assessment, clinical_recommendations, followup_required,
                       followup_at, clinical_review_status, clinical_source, record_reference,
                       record_source, recorded_by_user_id, verified_by_user_id, verified_at,
                       review_due_at, created_at, updated_at
                FROM prescriptions
                WHERE animal_id = ?
                ORDER BY prescriptions_id
                """;
        return executeQuery(sql, animalId);
    }

    public List<Prescriptions> getPrescriptionsByOrganization(long organizationId) throws SQLException {
        String sql = """
                SELECT prescriptions_id, prescribed_at, notes, animal_id,
                       organization_id, clinical_context, clinical_priority, observed_at,
                       clinical_findings, clinical_assessment, clinical_recommendations, followup_required,
                       followup_at, clinical_review_status, clinical_source, record_reference,
                       record_source, recorded_by_user_id, verified_by_user_id, verified_at,
                       review_due_at, created_at, updated_at
                FROM prescriptions
                WHERE organization_id = ?
                ORDER BY prescriptions_id
                """;
        return executeQuery(sql, organizationId);
    }

    public List<Prescriptions> getPrescriptionsByPriority(String priority) throws SQLException {
        String sql = """
                SELECT prescriptions_id, prescribed_at, notes, animal_id,
                       organization_id, clinical_context, clinical_priority, observed_at,
                       clinical_findings, clinical_assessment, clinical_recommendations, followup_required,
                       followup_at, clinical_review_status, clinical_source, record_reference,
                       record_source, recorded_by_user_id, verified_by_user_id, verified_at,
                       review_due_at, created_at, updated_at
                FROM prescriptions
                WHERE clinical_priority = ?
                ORDER BY prescriptions_id
                """;
        return executeQuery(sql, priority);
    }

    public List<Prescriptions> getPrescriptionsByClinicalReviewStatus(String clinicalReviewStatus) throws SQLException {
        String sql = """
                SELECT prescriptions_id, prescribed_at, notes, animal_id,
                       organization_id, clinical_context, clinical_priority, observed_at,
                       clinical_findings, clinical_assessment, clinical_recommendations, followup_required,
                       followup_at, clinical_review_status, clinical_source, record_reference,
                       record_source, recorded_by_user_id, verified_by_user_id, verified_at,
                       review_due_at, created_at, updated_at
                FROM prescriptions
                WHERE clinical_review_status = ?
                ORDER BY prescriptions_id
                """;
        return executeQuery(sql, clinicalReviewStatus);
    }

    public List<Prescriptions> getPrescriptionsRequiringFollowup() throws SQLException {
        String sql = """
                SELECT prescriptions_id, prescribed_at, notes, animal_id,
                       organization_id, clinical_context, clinical_priority, observed_at,
                       clinical_findings, clinical_assessment, clinical_recommendations, followup_required,
                       followup_at, clinical_review_status, clinical_source, record_reference,
                       record_source, recorded_by_user_id, verified_by_user_id, verified_at,
                       review_due_at, created_at, updated_at
                FROM prescriptions
                WHERE followup_required = TRUE
                ORDER BY prescriptions_id
                """;
        return executeQuery(sql);
    }

    public List<Prescriptions> getPrescriptionsByDateRange(LocalDateTime startDate, LocalDateTime endDate) throws SQLException {
        if (startDate == null || endDate == null || startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Invalid date range");
        }
        String sql = """
                SELECT prescriptions_id, prescribed_at, notes, animal_id,
                       organization_id, clinical_context, clinical_priority, observed_at,
                       clinical_findings, clinical_assessment, clinical_recommendations, followup_required,
                       followup_at, clinical_review_status, clinical_source, record_reference,
                       record_source, recorded_by_user_id, verified_by_user_id, verified_at,
                       review_due_at, created_at, updated_at
                FROM prescriptions
                WHERE prescribed_at BETWEEN ? AND ?
                ORDER BY prescriptions_id
                """;
        return executeQuery(sql, startDate, endDate);
    }

    public List<Prescriptions> getPrescriptionsByMedication(long medicationId) throws SQLException {
        String sql = """
                SELECT prescriptions_id, prescribed_at, notes, animal_id,
                       organization_id, clinical_context, clinical_priority, observed_at,
                       clinical_findings, clinical_assessment, clinical_recommendations, followup_required,
                       followup_at, clinical_review_status, clinical_source, record_reference,
                       record_source, recorded_by_user_id, verified_by_user_id, verified_at,
                       review_due_at, created_at, updated_at
                FROM prescriptions
                WHERE EXISTS (SELECT 1 FROM prescription_items
                        WHERE prescription_items.prescription_id = prescriptions.prescriptions_id
                        AND prescription_items.medication_id = ?)
                ORDER BY prescriptions_id
                """;
        return executeQuery(sql, medicationId);
    }

    public List<Prescriptions> getPrescriptionsByRecordedUser(long userId) throws SQLException {
        String sql = """
                SELECT prescriptions_id, prescribed_at, notes, animal_id,
                       organization_id, clinical_context, clinical_priority, observed_at,
                       clinical_findings, clinical_assessment, clinical_recommendations, followup_required,
                       followup_at, clinical_review_status, clinical_source, record_reference,
                       record_source, recorded_by_user_id, verified_by_user_id, verified_at,
                       review_due_at, created_at, updated_at
                FROM prescriptions
                WHERE recorded_by_user_id = ?
                ORDER BY prescriptions_id
                """;
        return executeQuery(sql, userId);
    }

    public List<Prescriptions> getPrescriptionsByVerifiedUser(long userId) throws SQLException {
        String sql = """
                SELECT prescriptions_id, prescribed_at, notes, animal_id,
                       organization_id, clinical_context, clinical_priority, observed_at,
                       clinical_findings, clinical_assessment, clinical_recommendations, followup_required,
                       followup_at, clinical_review_status, clinical_source, record_reference,
                       record_source, recorded_by_user_id, verified_by_user_id, verified_at,
                       review_due_at, created_at, updated_at
                FROM prescriptions
                WHERE verified_by_user_id = ?
                ORDER BY prescriptions_id
                """;
        return executeQuery(sql, userId);
    }

    public List<Prescriptions> getUnverifiedPrescriptions() throws SQLException {
        String sql = """
                SELECT prescriptions_id, prescribed_at, notes, animal_id,
                       organization_id, clinical_context, clinical_priority, observed_at,
                       clinical_findings, clinical_assessment, clinical_recommendations, followup_required,
                       followup_at, clinical_review_status, clinical_source, record_reference,
                       record_source, recorded_by_user_id, verified_by_user_id, verified_at,
                       review_due_at, created_at, updated_at
                FROM prescriptions
                WHERE verified_at IS NULL OR verified_by_user_id IS NULL
                ORDER BY prescriptions_id
                """;
        return executeQuery(sql);
    }

    public List<Prescriptions> getOverduePrescriptionReviews() throws SQLException {
        String sql = """
                SELECT prescriptions_id, prescribed_at, notes, animal_id,
                       organization_id, clinical_context, clinical_priority, observed_at,
                       clinical_findings, clinical_assessment, clinical_recommendations, followup_required,
                       followup_at, clinical_review_status, clinical_source, record_reference,
                       record_source, recorded_by_user_id, verified_by_user_id, verified_at,
                       review_due_at, created_at, updated_at
                FROM prescriptions
                WHERE review_due_at < CURRENT_TIMESTAMP AND (verified_at IS NULL OR verified_at < review_due_at)
                ORDER BY prescriptions_id
                """;
        return executeQuery(sql);
    }

    // ===== SELECT BY ID =====
    public Prescriptions getPrescriptionById(long id) throws SQLException {
        String sql = """
                SELECT prescriptions_id, prescribed_at, notes, animal_id,
                       organization_id, clinical_context, clinical_priority, observed_at,
                       clinical_findings, clinical_assessment, clinical_recommendations, followup_required,
                       followup_at, clinical_review_status, clinical_source, record_reference,
                       record_source, recorded_by_user_id, verified_by_user_id, verified_at,
                       review_due_at, created_at, updated_at
                FROM prescriptions
                WHERE prescriptions_id = ?
                """;
        List<Prescriptions> rows = executeQuery(sql, id);
        if (rows.isEmpty()) {
            return null;
        } else {
            return rows.get(0);
        }
    }

    // ===== COUNT =====
    public int countPrescriptions() throws SQLException {
        String sql = """
                SELECT COUNT(*)
                FROM prescriptions
                """;
        return executeCountQuery(sql);
    }

    public int countPrescriptionsByAnimal(long animalId) throws SQLException {
        String sql = """
                SELECT COUNT(*)
                FROM prescriptions
                WHERE animal_id = ?
                """;
        return executeCountQuery(sql, animalId);
    }

    public int countPrescriptionsByOrganization(long organizationId) throws SQLException {
        String sql = """
                SELECT COUNT(*)
                FROM prescriptions
                WHERE organization_id = ?
                """;
        return executeCountQuery(sql, organizationId);
    }

    public int countPrescriptionsByPriority(String priority) throws SQLException {
        String sql = """
                SELECT COUNT(*)
                FROM prescriptions
                WHERE clinical_priority = ?
                """;
        return executeCountQuery(sql, priority);
    }

    public int countPrescriptionsByMedication(long medicationId) throws SQLException {
        String sql = """
                SELECT COUNT(*)
                FROM prescriptions
                WHERE EXISTS (SELECT 1 FROM prescription_items
                        WHERE prescription_items.prescription_id = prescriptions.prescriptions_id
                        AND prescription_items.medication_id = ?)
                """;
        return executeCountQuery(sql, medicationId);
    }

    public int countPrescriptionsRequiringFollowup() throws SQLException {
        String sql = """
                SELECT COUNT(*)
                FROM prescriptions
                WHERE followup_required = TRUE
                """;
        return executeCountQuery(sql);
    }

    public int countUnverifiedPrescriptions() throws SQLException {
        String sql = """
                SELECT COUNT(*)
                FROM prescriptions
                WHERE verified_at IS NULL OR verified_by_user_id IS NULL
                """;
        return executeCountQuery(sql);
    }

    // ===== CRUD / EXISTS =====
    public boolean createPrescription(Prescriptions prescription) throws SQLException {
        long id = createPrescriptionAndReturnId(prescription);
        return id > 0;
    }

    public boolean updatePrescription(Prescriptions prescription) throws SQLException {
        validatePrescriptionForInsert(prescription);
        if (prescription.getPrescriptionId() <= 0) {
            throw new IllegalArgumentException("Valid ID required");
        }
        String sql = """
                UPDATE prescriptions
                SET prescribed_at = ?,
                    notes = ?,
                    animal_id = ?,
                    organization_id = ?,
                    clinical_context = ?,
                    clinical_priority = ?,
                    observed_at = ?,
                    clinical_findings = ?,
                    clinical_assessment = ?,
                    clinical_recommendations = ?,
                    followup_required = ?,
                    followup_at = ?,
                    clinical_review_status = ?,
                    clinical_source = ?,
                    record_reference = ?,
                    record_source = ?,
                    recorded_by_user_id = ?,
                    verified_by_user_id = ?,
                    verified_at = ?,
                    review_due_at = ?
                WHERE prescriptions_id = ?
                """;
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            bindPrescriptionParameters(ps, prescription);
            ps.setLong(21, prescription.getPrescriptionId());
            int affectedRows = ps.executeUpdate();
            return affectedRows == 1;
        }
    }

    public boolean updatePrescriptionPriority(long id, String priority) throws SQLException {
        String sql = """
                UPDATE prescriptions
                SET clinical_priority = ?
                WHERE prescriptions_id = ?
                """;
        return executeUpdate(sql, priority, id);
    }

    public boolean updatePrescriptionClinicalReviewStatus(long id, String reviewStatus) throws SQLException {
        String sql = """
                UPDATE prescriptions
                SET clinical_review_status = ?
                WHERE prescriptions_id = ?
                """;
        return executeUpdate(sql, reviewStatus, id);
    }

    public boolean updatePrescriptionFollowup(long id, Boolean followupRequired, LocalDateTime followupAt) throws SQLException {
        String sql = """
                UPDATE prescriptions
                SET followup_required = ?, followup_at = ?
                WHERE prescriptions_id = ?
                """;
        return executeUpdate(sql, followupRequired, followupAt, id);
    }

    public boolean updatePrescriptionNotes(long id, String notes) throws SQLException {
        String sql = """
                UPDATE prescriptions
                SET notes = ?
                WHERE prescriptions_id = ?
                """;
        return executeUpdate(sql, notes, id);
    }

    public boolean deletePrescription(long id) throws SQLException {
        String sql = """
                DELETE FROM prescriptions
                WHERE prescriptions_id = ?
                """;
        return executeUpdate(sql, id);
    }

    public boolean prescriptionExists(long id) throws SQLException {
        String sql = """
                SELECT EXISTS (SELECT 1 FROM prescriptions
                WHERE prescriptions_id = ?)
                """;
        int result = executeCountQuery(sql, id);
        return result == 1;
    }

    // ===== PAGINATION =====
    public List<Prescriptions> getPrescriptionsPaginated(int limit, int offset) throws SQLException {
        if (limit <= 0 || offset < 0) {
            throw new IllegalArgumentException("Invalid pagination");
        }
        String sql = """
                SELECT prescriptions_id, prescribed_at, notes, animal_id,
                       organization_id, clinical_context, clinical_priority, observed_at,
                       clinical_findings, clinical_assessment, clinical_recommendations, followup_required,
                       followup_at, clinical_review_status, clinical_source, record_reference,
                       record_source, recorded_by_user_id, verified_by_user_id, verified_at,
                       review_due_at, created_at, updated_at
                FROM prescriptions
                ORDER BY prescriptions_id
                LIMIT ? OFFSET ?
                """;
        return executeQuery(sql, limit, offset);
    }

    public List<Prescriptions> getPrescriptionsByOrganizationPaginated(long organizationId, int limit, int offset) throws SQLException {
        if (limit <= 0 || offset < 0) {
            throw new IllegalArgumentException("Invalid pagination");
        }
        String sql = """
                SELECT prescriptions_id, prescribed_at, notes, animal_id,
                       organization_id, clinical_context, clinical_priority, observed_at,
                       clinical_findings, clinical_assessment, clinical_recommendations, followup_required,
                       followup_at, clinical_review_status, clinical_source, record_reference,
                       record_source, recorded_by_user_id, verified_by_user_id, verified_at,
                       review_due_at, created_at, updated_at
                FROM prescriptions
                WHERE organization_id = ?
                ORDER BY prescriptions_id
                LIMIT ? OFFSET ?
                """;
        return executeQuery(sql, organizationId, limit, offset);
    }

    private Prescriptions mapPrescription(ResultSet rs) throws SQLException {
        Prescriptions prescription = new Prescriptions();
        prescription.setPrescriptionId(rs.getLong("prescriptions_id"));
        prescription.setPrescribedAt(getNullableDateTime(rs, "prescribed_at"));
        prescription.setNotes(rs.getString("notes"));
        prescription.setAnimalId(getNullableLong(rs, "animal_id"));
        prescription.setOrganizationId(getNullableLong(rs, "organization_id"));
        prescription.setClinicalContext(rs.getString("clinical_context"));
        prescription.setClinicalPriority(rs.getString("clinical_priority"));
        prescription.setObservedAt(getNullableDateTime(rs, "observed_at"));
        prescription.setClinicalFindings(rs.getString("clinical_findings"));
        prescription.setClinicalAssessment(rs.getString("clinical_assessment"));
        prescription.setClinicalRecommendations(rs.getString("clinical_recommendations"));
        prescription.setFollowupRequired(getNullableBoolean(rs, "followup_required"));
        prescription.setFollowupAt(getNullableDateTime(rs, "followup_at"));
        prescription.setClinicalReviewStatus(rs.getString("clinical_review_status"));
        prescription.setClinicalSource(rs.getString("clinical_source"));
        prescription.setRecordReference(rs.getString("record_reference"));
        prescription.setRecordSource(rs.getString("record_source"));
        prescription.setRecordedByUserId(getNullableLong(rs, "recorded_by_user_id"));
        prescription.setVerifiedByUserId(getNullableLong(rs, "verified_by_user_id"));
        prescription.setVerifiedAt(getNullableDateTime(rs, "verified_at"));
        prescription.setReviewDueAt(getNullableDateTime(rs, "review_due_at"));
        prescription.setCreatedAt(getNullableDateTime(rs, "created_at"));
        prescription.setUpdatedAt(getNullableDateTime(rs, "updated_at"));
        return prescription;
    }

    private List<Prescriptions> executeQuery(String sql, Object... parameters) throws SQLException {
        List<Prescriptions> results = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            bindParameters(ps, parameters);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Prescriptions examination = mapPrescription(rs);
                    results.add(examination);
                }
            }
        }
        return results;
    }

    private int executeCountQuery(String sql, Object... parameters) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            bindParameters(ps, parameters);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Math.toIntExact(rs.getLong(1));
                }
                throw new SQLException("Count query returned no row");
            }
        }
    }

    private boolean executeUpdate(String sql, Object... parameters) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            bindParameters(ps, parameters);
            int affectedRows = ps.executeUpdate();
            return affectedRows == 1;
        }
    }

    // ===== NULLABLE FIELDS - IMPLEMENTED =====
    private Long getNullableLong(ResultSet rs, String columnName) throws SQLException {
        long value = rs.getLong(columnName);
        if (rs.wasNull()) {
            return null;
        }
        return value;
    }

    private Boolean getNullableBoolean(ResultSet rs, String columnName) throws SQLException {
        boolean value = rs.getBoolean(columnName);
        if (rs.wasNull()) {
            return null;
        }
        return value;
    }

    private LocalDateTime getNullableDateTime(ResultSet rs, String columnName) throws SQLException {
        return rs.getObject(columnName, LocalDateTime.class);
    }

    private void setNullableLong(PreparedStatement ps, int index, Long value) throws SQLException {
        if (value == null) {
            ps.setNull(index, Types.BIGINT);
        } else {
            ps.setLong(index, value);
        }
    }

    private void setNullableBoolean(PreparedStatement ps, int index, Boolean value) throws SQLException {
        if (value == null) {
            ps.setNull(index, Types.BOOLEAN);
        } else {
            ps.setBoolean(index, value);
        }
    }

    private void setNullableDateTime(PreparedStatement ps, int index, LocalDateTime value) throws SQLException {
        if (value == null) {
            ps.setNull(index, Types.TIMESTAMP);
        } else {
            ps.setObject(index, value);
        }
    }

    private void setNullableString(PreparedStatement ps, int index, String value) throws SQLException {
        if (value == null) {
            ps.setNull(index, Types.VARCHAR);
        } else {
            ps.setString(index, value);
        }
    }

    private void bindPrescriptionParameters(PreparedStatement ps, Prescriptions prescription) throws SQLException {
        setNullableDateTime(ps, 1, prescription.getPrescribedAt());
        setNullableString(ps, 2, prescription.getNotes());
        setNullableLong(ps, 3, prescription.getAnimalId());
        setNullableLong(ps, 4, prescription.getOrganizationId());
        setNullableString(ps, 5, prescription.getClinicalContext());
        setNullableString(ps, 6, prescription.getClinicalPriority());
        setNullableDateTime(ps, 7, prescription.getObservedAt());
        setNullableString(ps, 8, prescription.getClinicalFindings());
        setNullableString(ps, 9, prescription.getClinicalAssessment());
        setNullableString(ps, 10, prescription.getClinicalRecommendations());
        setNullableBoolean(ps, 11, prescription.getFollowupRequired());
        setNullableDateTime(ps, 12, prescription.getFollowupAt());
        setNullableString(ps, 13, prescription.getClinicalReviewStatus());
        setNullableString(ps, 14, prescription.getClinicalSource());
        setNullableString(ps, 15, prescription.getRecordReference());
        setNullableString(ps, 16, prescription.getRecordSource());
        setNullableLong(ps, 17, prescription.getRecordedByUserId());
        setNullableLong(ps, 18, prescription.getVerifiedByUserId());
        setNullableDateTime(ps, 19, prescription.getVerifiedAt());
        setNullableDateTime(ps, 20, prescription.getReviewDueAt());
    }

    private void validatePrescriptionForInsert(Prescriptions prescription) {
        if (prescription == null || prescription.getPrescribedAt() == null) {
            throw new IllegalArgumentException("Prescription and prescribed date are required");
        }
    }

    public long createPrescriptionAndReturnId(Prescriptions prescription) throws SQLException {
        validatePrescriptionForInsert(prescription);
        String sql = """
                INSERT INTO prescriptions (
                    prescribed_at,
                    notes,
                    animal_id,
                    organization_id,
                    clinical_context,
                    clinical_priority,
                    observed_at,
                    clinical_findings,
                    clinical_assessment,
                    clinical_recommendations,
                    followup_required,
                    followup_at,
                    clinical_review_status,
                    clinical_source,
                    record_reference,
                    record_source,
                    recorded_by_user_id,
                    verified_by_user_id,
                    verified_at,
                    review_due_at
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try {
                long id;
                try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    bindPrescriptionParameters(ps, prescription);
                    if (ps.executeUpdate() != 1) {
                        throw new SQLException("Insert failed");
                    }
                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (!rs.next()) {
                            throw new SQLException("Generated ID missing");
                        }
                        id = rs.getLong(1);
                    }
                }
                connection.commit();
                prescription.setPrescriptionId(id);
                return id;
            } catch (SQLException | RuntimeException e) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }
                throw e;
            }
        }
    }

    // ===== TRANSACTION - IMPLEMENTED =====
    public boolean updateTwoPrescriptionsTransaction(long firstId, long secondId, String reviewStatus) throws SQLException {
        if (firstId <= 0 || secondId <= 0 || firstId == secondId) {
            throw new IllegalArgumentException("Two distinct positive IDs required");
        }
        String sql = "UPDATE prescriptions SET clinical_review_status = ? WHERE prescriptions_id = ?";
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try {
                int firstUpdate, secondUpdate;
                try (PreparedStatement ps = connection.prepareStatement(sql)) {
                    ps.setString(1, reviewStatus);
                    ps.setLong(2, firstId);
                    firstUpdate = ps.executeUpdate();
                    ps.setLong(2, secondId);
                    secondUpdate = ps.executeUpdate();
                }
                if (firstUpdate == 1 && secondUpdate == 1) {
                    connection.commit();
                    return true;
                }
                connection.rollback();
                return false;
            } catch (SQLException | RuntimeException e) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }
                throw e;
            }
        }
    }

    // ===== BATCH - IMPLEMENTED =====
    public int[] createPrescriptionsBatch(List<Prescriptions> prescriptions) throws SQLException {
        if (prescriptions == null) {
            throw new IllegalArgumentException("List is required");
        }
        if (prescriptions.isEmpty()) {
            return new int[0];
        }
        for (Prescriptions prescription : prescriptions) {
            validatePrescriptionForInsert(prescription);
        }
        String sql = """
                INSERT INTO prescriptions (
                    prescribed_at,
                    notes,
                    animal_id,
                    organization_id,
                    clinical_context,
                    clinical_priority,
                    observed_at,
                    clinical_findings,
                    clinical_assessment,
                    clinical_recommendations,
                    followup_required,
                    followup_at,
                    clinical_review_status,
                    clinical_source,
                    record_reference,
                    record_source,
                    recorded_by_user_id,
                    verified_by_user_id,
                    verified_at,
                    review_due_at
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try {
                int[] results;
                try (PreparedStatement ps = connection.prepareStatement(sql)) {
                    for (Prescriptions prescription : prescriptions) {
                        bindPrescriptionParameters(ps, prescription);
                        ps.addBatch();
                    }
                    results = ps.executeBatch();
                    if (results.length != prescriptions.size()) {
                        throw new SQLException("Incomplete batch");
                    }
                    for (int result : results) {
                        if (result != 1 && result != Statement.SUCCESS_NO_INFO) {
                            throw new SQLException("Batch failed");
                        }
                    }
                    ps.clearBatch();
                }
                connection.commit();
                return results;
            } catch (SQLException | RuntimeException e) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }
                throw e;
            }
        }
    }

    // ===== STORED PROCEDURE - IMPLEMENTED (requires SQL setup) =====
    public long countPrescriptionsUsingProcedure(long organizationId) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             CallableStatement cs = connection.prepareCall("{CALL CountPrescriptionsByOrganization(?, ?)}")) {
            cs.setLong(1, organizationId);
            cs.registerOutParameter(2, Types.BIGINT);
            cs.execute();
            return cs.getLong(2);
        }
    }

    private void bindParameters(PreparedStatement ps, Object... parameters) throws SQLException {
        for (int i = 0; i < parameters.length; i++) {
            ps.setObject(i + 1, parameters[i]);
        }
    }
}
