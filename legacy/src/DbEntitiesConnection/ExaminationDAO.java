package DbEntitiesConnection;

import Model.Health.Examination;
import Util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ExaminationDAO {


    // CONNECTION
    public void testConnection() throws SQLException {

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            System.out.println("Connection successful");
        }
    }

    // SELECT METHODS

    public List<Examination> getAllExaminations() throws SQLException {

        String sql = """
                 SELECT clinical_examinations_id, name, description, status, medical_visit_id,organization_id,
                created_at,updated_at,clinical_context,clinical_priority,observed_at, clinical_findings, clinical_assessment,
                clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source, record_reference, 
                  record_source, recorded_by_user_id, verified_by_user_id, verified_at, review_due_at
                  FROM clinical_examinations
                  ORDER BY clinical_examinations_id;
                """;
        return executeQuery(sql);
    }
    public Examination getExaminationById(long id) throws SQLException {

        String sql = """
                SELECT clinical_examinations_id, name, description,
                status, medical_visit_id, organization_id,
                created_at, updated_at, clinical_context,
                clinical_priority, observed_at, clinical_findings,
                clinical_assessment, clinical_recommendations,
                followup_required, followup_at, clinical_review_status,
                clinical_source, record_reference, record_source,
                recorded_by_user_id, verified_by_user_id,
                verified_at, review_due_at
                FROM clinical_examinations
                WHERE clinical_examinations_id = ?;
                """;

        List<Examination> rows = executeQuery(sql, id);

        if (rows.isEmpty()) {
            return null;
        } else {
            return rows.get(0);
        }
    }
    public List<Examination> getExaminationsByMedicalVisit(long medicalVisitId) throws SQLException {
        String sql = """
                SELECT clinical_examinations_id, name, description, status,
                       medical_visit_id, organization_id, created_at, updated_at,
                       clinical_context, clinical_priority, observed_at, clinical_findings,
                       clinical_assessment, clinical_recommendations, followup_required, followup_at,
                       clinical_review_status, clinical_source, record_reference, record_source,
                       recorded_by_user_id, verified_by_user_id, verified_at, review_due_at
                FROM clinical_examinations
                WHERE medical_visit_id = ?
                ORDER BY clinical_examinations_id
                """;

        return executeQuery(sql, medicalVisitId);
    }

    public List<Examination> getExaminationsByOrganization(long organizationId) throws SQLException {

        String sql = """
                SELECT clinical_examinations_id, name, description, status,
                       medical_visit_id, organization_id, created_at, updated_at,
                       clinical_context, clinical_priority, observed_at, clinical_findings,
                       clinical_assessment, clinical_recommendations, followup_required, followup_at,
                       clinical_review_status, clinical_source, record_reference, record_source,
                       recorded_by_user_id, verified_by_user_id, verified_at, review_due_at
                FROM clinical_examinations
                WHERE organization_id = ?
                ORDER BY clinical_examinations_id
                """;
        return executeQuery(sql, organizationId);
    }

    public List<Examination> getExaminationsByStatus(String status) throws SQLException {

        String sql = """
                SELECT clinical_examinations_id, name, description, status,
                       medical_visit_id, organization_id, created_at, updated_at,
                       clinical_context, clinical_priority, observed_at, clinical_findings,
                       clinical_assessment, clinical_recommendations, followup_required, followup_at,
                       clinical_review_status, clinical_source, record_reference, record_source,
                       recorded_by_user_id, verified_by_user_id, verified_at, review_due_at
                FROM clinical_examinations
                WHERE status = ?
                ORDER BY clinical_examinations_id
                """;
        return executeQuery(sql, status);
    }

    public List<Examination> getExaminationsByAnimal(long animalId) throws SQLException {
        String sql = """
                SELECT clinical_examinations.*
                FROM clinical_examinations
                JOIN medical_visits ON clinical_examinations.medical_visit_id = medical_visits.medical_visits_id
                WHERE medical_visits.animal_id = ?
                ORDER BY clinical_examinations.clinical_examinations_id
                """;
        return executeQuery(sql, animalId);
    }

    public List<Examination> getExaminationsByPriority(String priority) throws SQLException {
        String sql = """
                SELECT clinical_examinations_id, name, description, status,
                       medical_visit_id, organization_id, created_at, updated_at,
                       clinical_context, clinical_priority, observed_at, clinical_findings,
                       clinical_assessment, clinical_recommendations, followup_required, followup_at,
                       clinical_review_status, clinical_source, record_reference, record_source,
                       recorded_by_user_id, verified_by_user_id, verified_at, review_due_at
                FROM clinical_examinations
                WHERE clinical_priority = ?
                ORDER BY clinical_examinations_id
                """;
        return executeQuery(sql, priority);
    }

    public List<Examination> getExaminationsRequiringFollowup() throws SQLException {
        String sql = """
                SELECT clinical_examinations_id, name, description, status,
                       medical_visit_id, organization_id, created_at, updated_at,
                       clinical_context, clinical_priority, observed_at, clinical_findings,
                       clinical_assessment, clinical_recommendations, followup_required, followup_at,
                       clinical_review_status, clinical_source, record_reference, record_source,
                       recorded_by_user_id, verified_by_user_id, verified_at, review_due_at
                FROM clinical_examinations
                WHERE followup_required = TRUE
                ORDER BY clinical_examinations_id
                """;
        return executeQuery(sql);
    }

    public List<Examination> getExaminationsByDateRange(LocalDateTime startDate, LocalDateTime endDate) throws SQLException {

        if (startDate == null || endDate == null || startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Invalid date range");
        }
        String sql = """
                SELECT clinical_examinations_id, name, description, status,
                       medical_visit_id, organization_id, created_at, updated_at,
                       clinical_context, clinical_priority, observed_at, clinical_findings,
                       clinical_assessment, clinical_recommendations, followup_required, followup_at,
                       clinical_review_status, clinical_source, record_reference, record_source,
                       recorded_by_user_id, verified_by_user_id, verified_at, review_due_at
                FROM clinical_examinations
                WHERE observed_at BETWEEN ? AND ?
                ORDER BY clinical_examinations_id
                """;
        return executeQuery(sql, startDate, endDate);
    }

    // COUNT METHODS
    public int countExaminations() throws SQLException {

        String sql = """
                SELECT COUNT(*)
                FROM clinical_examinations
                """;
        return executeCountQuery(sql);

    }

    public int countExaminationsByMedicalVisit(long medicalVisitId) throws SQLException {
        String sql = """
                SELECT COUNT(*)
                FROM clinical_examinations
                WHERE medical_visit_id = ?
                """;
        return executeCountQuery(sql, medicalVisitId);
    }

    public int countExaminationsByOrganization(long organizationId) throws SQLException {
        String sql = """
                SELECT COUNT(*)
                FROM clinical_examinations
                WHERE organization_id = ?
                """;
        return executeCountQuery(sql, organizationId);
    }

    public int countExaminationsByStatus(String status) throws SQLException {
        String sql = """
                SELECT COUNT(*)
                FROM clinical_examinations
                WHERE status = ?
                """;
        return executeCountQuery(sql, status);
    }

    public int countExaminationsByAnimal(long animalId) throws SQLException {
        String sql = """
                SELECT COUNT(*)
                FROM clinical_examinations
                JOIN medical_visits ON clinical_examinations.medical_visit_id = medical_visits.medical_visits_id
                WHERE medical_visits.animal_id = ?
                """;
        return executeCountQuery(sql, animalId);
    }

    // INSERT METHODS
    public boolean createExamination(Examination examination) throws SQLException {
        long id = createExaminationAndReturnId(examination);
        return id > 0;
    }

    // GENERATED KEYS
    public long createExaminationAndReturnId(Examination examination) throws SQLException {
        String sql = """
                INSERT INTO clinical_examinations
                (name, description, status, medical_visit_id, organization_id,
                clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment,
                clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source,
                record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at,
                review_due_at)
                VALUES (?, ?, ?, ?, ?,
                ?, ?, ?, ?, ?,
                ?, ?, ?, ?, ?,
                ?, ?, ?, ?, ?,
                ?)
                """;
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try {
                long id;
                try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    bindExamination(ps, examination);
                    int affectedRows = ps.executeUpdate();
                    if (affectedRows != 1) {
                        throw new SQLException("Examination was not created");
                    }
                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (rs.next()) {
                            id = rs.getLong(1);
                        } else {
                            throw new SQLException("Generated ID was not returned");
                        }
                    }
                }
                connection.commit();
                examination.setExaminationId(id);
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

    // UPDATE METHODS


    public boolean updateExamination(Examination examination) throws SQLException {
        if (examination == null || examination.getExaminationId() <= 0) {
            throw new IllegalArgumentException("Valid examination required");
        }
        String sql = """
                UPDATE clinical_examinations
                SET name = ?,
                    description = ?,
                    status = ?,
                    medical_visit_id = ?,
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
                WHERE clinical_examinations_id = ?
                """;
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            bindExamination(ps, examination);
            ps.setLong(22, examination.getExaminationId());
            int affectedRows = ps.executeUpdate();
            return affectedRows == 1;
        }
    }


    public boolean updateExaminationStatus(long id, String status) throws SQLException {
        String sql = """
                UPDATE clinical_examinations
                SET status = ?
                WHERE clinical_examinations_id = ?
                """;
        return executeUpdate(sql, status, id);
    }

    // DELETE METHODS

    public boolean deleteExamination(long id) throws SQLException {
        String sql = """
                DELETE FROM clinical_examinations
                WHERE clinical_examinations_id = ?
                """;
        return executeUpdate(sql, id);
    }


    // EXISTS METHODS

    public boolean examinationExists(long id) throws SQLException {
        String sql = """
                SELECT EXISTS(SELECT 1 FROM clinical_examinations
                WHERE clinical_examinations_id = ?)
                """;
        int result = executeCountQuery(sql, id);
        return result == 1;
    }


    // OBJECT MAPPING

    private Examination mapExamination(ResultSet rs)
            throws SQLException {
        Examination examination = new Examination();
        examination.setExaminationId(rs.getLong("clinical_examinations_id"));
        examination.setName(rs.getString("name"));
        examination.setDescription(rs.getString("description"));
        examination.setStatus(rs.getString("status"));
        examination.setMedicalVisitId(getNullableLong(rs, "medical_visit_id"));
        examination.setOrganizationId(getNullableLong(rs, "organization_id"));
        examination.setClinicalContext(rs.getString("clinical_context"));
        examination.setClinicalPriority(rs.getString("clinical_priority"));
        examination.setObservedAt(getNullableDateTime(rs, "observed_at"));
        examination.setClinicalFindings(rs.getString("clinical_findings"));
        examination.setClinicalAssessment(rs.getString("clinical_assessment"));
        examination.setClinicalRecommendations(rs.getString("clinical_recommendations"));
        examination.setFollowupRequired(getNullableBoolean(rs, "followup_required"));
        examination.setFollowupAt(getNullableDateTime(rs, "followup_at"));
        examination.setClinicalReviewStatus(rs.getString("clinical_review_status"));
        examination.setClinicalSource(rs.getString("clinical_source"));
        examination.setRecordReference(rs.getString("record_reference"));
        examination.setRecordSource(rs.getString("record_source"));
        examination.setRecordedByUserId(getNullableLong(rs, "recorded_by_user_id"));
        examination.setVerifiedByUserId(getNullableLong(rs, "verified_by_user_id"));
        examination.setVerifiedAt(getNullableDateTime(rs, "verified_at"));
        examination.setReviewDueAt(getNullableDateTime(rs, "review_due_at"));
        examination.setCreatedAt(getNullableDateTime(rs, "created_at"));
        examination.setUpdatedAt(getNullableDateTime(rs, "updated_at"));
        return examination;
    }


    // QUERY HELPER METHODS

    private List<Examination> executeQuery(
            String sql, Object... parameters)
            throws SQLException {
        List<Examination> results = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            bindParameters(ps, parameters);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Examination examination = mapExamination(rs);
                    results.add(examination);
                }
            }
        }
        return results;
    }

    private int executeCountQuery(
            String sql, Object... parameters)
            throws SQLException {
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

    private boolean executeUpdate(
            String sql, Object... parameters)
            throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            bindParameters(ps, parameters);
            int affectedRows = ps.executeUpdate();
            return affectedRows == 1;
        }
    }

    // NULLABLE RESULTSET METHODS - IMPLEMENTED

    private Long getNullableLong(
            ResultSet rs, String columnName)
            throws SQLException {
        long value = rs.getLong(columnName);
        if (rs.wasNull()) {
            return null;
        }
        return value;
    }

    // rs.wasNull() - BOOLEAN
    private Boolean getNullableBoolean(
            ResultSet rs, String columnName)
            throws SQLException {
        boolean value = rs.getBoolean(columnName);
        if (rs.wasNull()) {
            return null;
        }
        return value;
    }

    // NULLABLE DATETIME
    private LocalDateTime getNullableDateTime(
            ResultSet rs, String columnName)
            throws SQLException {
        return rs.getObject(
                columnName, LocalDateTime.class);
    }

    // NULLABLE PREPAREDSTATEMENT - IMPLEMENTED

    private void setNullableLong(
            PreparedStatement ps,
            int index,
            Long value) throws SQLException {
        if (value == null) {
            ps.setNull(index, Types.BIGINT);
        } else {
            ps.setLong(index, value);
        }
    }

    // ps.setNull() - BOOLEAN
    private void setNullableBoolean(
            PreparedStatement ps,
            int index,
            Boolean value) throws SQLException {
        if (value == null) {
            ps.setNull(index, Types.BOOLEAN);
        } else {
            ps.setBoolean(index, value);
        }
    }

    // ps.setNull() - DATETIME
    private void setNullableDateTime(
            PreparedStatement ps,
            int index,
            LocalDateTime value) throws SQLException {
        if (value == null) {
            ps.setNull(index, Types.TIMESTAMP);
        } else {
            ps.setObject(index, value);
        }
    }

    // ps.setNull() - STRING
    private void setNullableString(
            PreparedStatement ps,
            int index,
            String value) throws SQLException {
        if (value == null) {
            ps.setNull(index, Types.VARCHAR);
        } else {
            ps.setString(index, value);
        }
    }


    // TRANSACTIONS - ADVANCED / IMPLEMENTED

    public boolean updateTwoExaminationsTransaction(
            long firstId,
            long secondId,
            String status) throws SQLException {
        if (firstId == secondId) {
            throw new IllegalArgumentException(
                    "Two different examination IDs are required");
        }
        String sql = """
                UPDATE clinical_examinations
                SET status = ?
                WHERE clinical_examinations_id = ?
                """;
        try (Connection connection =
                     DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement ps =
                         connection.prepareStatement(sql)) {
                // FIRST UPDATE
                ps.setString(1, status);
                ps.setLong(2, firstId);
                int firstUpdate = ps.executeUpdate();
                // SECOND UPDATE
                ps.setString(1, status);
                ps.setLong(2, secondId);
                int secondUpdate = ps.executeUpdate();

                // TRANSACTION RESULT
                if (firstUpdate == 1 && secondUpdate == 1) {
                    connection.commit();
                    return true;
                } else {
                    connection.rollback();
                    return false;
                }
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

    // BATCH OPERATIONS - ADVANCED / IMPLEMENTED

    public int[] createExaminationsBatch(
            List<Examination> examinations)
            throws SQLException {
        if (examinations == null) {
            throw new IllegalArgumentException("List required");
        }
        if (examinations.isEmpty()) {
            return new int[0];
        }
        String sql = """
                INSERT INTO clinical_examinations
                (name, description, status, medical_visit_id, organization_id,
                clinical_context, clinical_priority, observed_at, clinical_findings, clinical_assessment,
                clinical_recommendations, followup_required, followup_at, clinical_review_status, clinical_source,
                record_reference, record_source, recorded_by_user_id, verified_by_user_id, verified_at,
                review_due_at)
                VALUES (?, ?, ?, ?, ?,
                ?, ?, ?, ?, ?,
                ?, ?, ?, ?, ?,
                ?, ?, ?, ?, ?,
                ?)
                """;
        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try {
                int[] results;
                try (PreparedStatement ps = connection.prepareStatement(sql)) {
                    for (Examination examination : examinations) {
                        bindExamination(ps, examination);
                        ps.addBatch();
                    }
                    results = ps.executeBatch();
                    if (results.length != examinations.size()) {
                        throw new SQLException("Incomplete batch");
                    }
                    for (int result : results) {
                        if (result != 1 && result != Statement.SUCCESS_NO_INFO) {
                            throw new SQLException("Batch failed");
                        }
                    }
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


    // STORED PROCEDURES - ADVANCED / IMPLEMENTED

    public long countExaminationsUsingProcedure(
            long organizationId) throws SQLException {
        String sql =
                "{CALL CountExaminationsByOrganization(?, ?)}";
        try (Connection connection =
                     DatabaseConnection.getConnection();
             CallableStatement cs =
                     connection.prepareCall(sql)) {
            cs.setLong(1, organizationId);
            cs.registerOutParameter(2, Types.BIGINT);
            cs.execute();
            return cs.getLong(2);
        }
    }

    private void bindExamination(PreparedStatement ps, Examination examination) throws SQLException {
        if (examination == null) {
            throw new IllegalArgumentException("Examination required");
        }
        setNullableString(ps, 1, examination.getName());
        setNullableString(ps, 2, examination.getDescription());
        setNullableString(ps, 3, examination.getStatus());
        setNullableLong(ps, 4, examination.getMedicalVisitId());
        setNullableLong(ps, 5, examination.getOrganizationId());
        setNullableString(ps, 6, examination.getClinicalContext());
        setNullableString(ps, 7, examination.getClinicalPriority());
        setNullableDateTime(ps, 8, examination.getObservedAt());
        setNullableString(ps, 9, examination.getClinicalFindings());
        setNullableString(ps, 10, examination.getClinicalAssessment());
        setNullableString(ps, 11, examination.getClinicalRecommendations());
        setNullableBoolean(ps, 12, examination.getFollowupRequired());
        setNullableDateTime(ps, 13, examination.getFollowupAt());
        setNullableString(ps, 14, examination.getClinicalReviewStatus());
        setNullableString(ps, 15, examination.getClinicalSource());
        setNullableString(ps, 16, examination.getRecordReference());
        setNullableString(ps, 17, examination.getRecordSource());
        setNullableLong(ps, 18, examination.getRecordedByUserId());
        setNullableLong(ps, 19, examination.getVerifiedByUserId());
        setNullableDateTime(ps, 20, examination.getVerifiedAt());
        setNullableDateTime(ps, 21, examination.getReviewDueAt());
    }

    private void bindParameters(PreparedStatement ps, Object... parameters) throws SQLException {
        for (int i = 0; i < parameters.length; i++) {
            ps.setObject(i + 1, parameters[i]);
        }
    }
}
