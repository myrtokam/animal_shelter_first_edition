
package DbEntitiesConnection;

import Model.Health.MedicalCondition;
import Util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MedicalConditionDAO {

    // =====================================================
    // BASE SELECT
    // =====================================================

    private static final String BASE_SELECT = """
            SELECT mc.*,
                   v.name AS veterinarian_name
            FROM medical_conditions mc
            LEFT JOIN veterinarians v
                ON mc.veterinarian_id = v.veterinarians_id
            """;

    // =====================================================
    // CONNECTION
    // =====================================================

    public void testConnection() throws SQLException {

        try (Connection connection =
                     DatabaseConnection.getConnection()) {

            System.out.println("Connection successful");
        }
    }

    // =====================================================
    // SELECT METHODS
    // =====================================================

    // Επιστρέφει όλες τις παθήσεις.
    public List<MedicalCondition> getAllMedicalConditions()
            throws SQLException {

        String sql = BASE_SELECT + """
                ORDER BY mc.medical_conditions_id
                """;

        return executeQuery(sql);
    }

    // Επιστρέφει μία πάθηση βάσει ID.
    public MedicalCondition getConditionById(long conditionId)
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE mc.medical_conditions_id = ?
                """;

        List<MedicalCondition> conditions =
                executeQuery(sql, conditionId);

        if (conditions.isEmpty()) {
            return null;
        }

        return conditions.get(0);
    }

    // Επιστρέφει όλες τις παθήσεις ενός ζώου.
    public List<MedicalCondition> getConditionsByAnimal(
            long animalId) throws SQLException {

        String sql = BASE_SELECT + """
                WHERE mc.animal_id = ?
                ORDER BY mc.diagnosis_date DESC
                """;

        return executeQuery(sql, animalId);
    }

    // Επιστρέφει τις ενεργές παθήσεις.
    public List<MedicalCondition> getActiveConditionsByAnimal(
            long animalId) throws SQLException {

        String sql = BASE_SELECT + """
                WHERE mc.animal_id = ?
                AND mc.status = 'ACTIVE'
                """;

        return executeQuery(sql, animalId);
    }

    // Επιστρέφει τις χρόνιες παθήσεις.
    public List<MedicalCondition> getChronicConditionsByAnimal(
            long animalId) throws SQLException {

        String sql = BASE_SELECT + """
                WHERE mc.animal_id = ?
                AND mc.is_chronic = TRUE
                """;

        return executeQuery(sql, animalId);
    }

    // Επιστρέφει τις παθήσεις που έχουν υποχωρήσει.
    public List<MedicalCondition> getResolvedConditionsByAnimal(
            long animalId) throws SQLException {

        String sql = BASE_SELECT + """
                WHERE mc.animal_id = ?
                AND mc.status = 'RESOLVED'
                """;

        return executeQuery(sql, animalId);
    }

    // Αναζήτηση βάσει ημερομηνίας διάγνωσης.
    public List<MedicalCondition> getConditionsByDiagnosisDate(
            LocalDate diagnosisDate) throws SQLException {

        String sql = BASE_SELECT + """
                WHERE mc.diagnosis_date = ?
                """;

        return executeQuery(sql, diagnosisDate);
    }

    // Αναζήτηση βάσει κατάστασης.
    public List<MedicalCondition> getConditionsByStatus(
            String status) throws SQLException {

        String sql = BASE_SELECT + """
                WHERE mc.status = ?
                """;

        return executeQuery(sql, status);
    }

    // Αναζήτηση βάσει ονόματος.
    public List<MedicalCondition> getConditionsByName(
            String name) throws SQLException {

        String sql = BASE_SELECT + """
                WHERE mc.name LIKE ?
                ORDER BY mc.name
                """;

        return executeQuery(sql, "%" + name + "%");
    }

    // Αναζήτηση βάσει κτηνιάτρου.
    public List<MedicalCondition> getConditionsByVeterinarian(
            long veterinarianId) throws SQLException {

        String sql = BASE_SELECT + """
                WHERE mc.veterinarian_id = ?
                """;

        return executeQuery(sql, veterinarianId);
    }

    // Αναζήτηση βάσει οργανισμού.
    public List<MedicalCondition> getConditionsByOrganization(
            long organizationId) throws SQLException {

        String sql = BASE_SELECT + """
                WHERE mc.organization_id = ?
                """;

        return executeQuery(sql, organizationId);
    }

    // Αναζήτηση βάσει ιατρικού φακέλου.
    public List<MedicalCondition> getConditionsByMedicalRecord(
            long medicalRecordId) throws SQLException {

        String sql = BASE_SELECT + """
                WHERE mc.medical_record_id = ?
                """;

        return executeQuery(sql, medicalRecordId);
    }

    // Αναζήτηση βάσει κλινικής προτεραιότητας.
    public List<MedicalCondition> getConditionsByClinicalPriority(
            String priority) throws SQLException {

        String sql = BASE_SELECT + """
                WHERE mc.clinical_priority = ?
                """;

        return executeQuery(sql, priority);
    }

    // Αναζήτηση βάσει κατάστασης διάγνωσης.
    public List<MedicalCondition> getConditionsByDiagnosisStatus(
            String diagnosisStatus) throws SQLException {

        String sql = BASE_SELECT + """
                WHERE mc.diagnosis_status = ?
                """;

        return executeQuery(sql, diagnosisStatus);
    }

    // Παθήσεις που απαιτούν επανεξέταση.
    public List<MedicalCondition> getConditionsRequiringFollowup()
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE mc.followup_required = TRUE
                ORDER BY mc.followup_at
                """;

        return executeQuery(sql);
    }

    // Εκπρόθεσμες επανεξετάσεις.
    public List<MedicalCondition> getOverdueFollowups()
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE mc.followup_required = TRUE
                AND mc.followup_at IS NOT NULL
                AND mc.followup_at < CURRENT_TIMESTAMP
                ORDER BY mc.followup_at
                """;

        return executeQuery(sql);
    }

    // Επείγουσες και κρίσιμες περιπτώσεις.
    public List<MedicalCondition> getEmergencyConditions()
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE mc.clinical_priority
                IN ('EMERGENCY', 'CRITICAL')
                """;

        return executeQuery(sql);
    }

    // Εγγραφές χωρίς κτηνιατρική έγκριση.
    public List<MedicalCondition> getUnsignedConditions()
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE mc.veterinary_signoff_at IS NULL
                """;

        return executeQuery(sql);
    }

    // =====================================================
    // COUNT METHODS
    // =====================================================

    // Μετρά τις παθήσεις ενός ζώου.
    public long countConditionsByAnimal(long animalId)
            throws SQLException {

        String sql = """
                SELECT COUNT(*) AS total
                FROM medical_conditions
                WHERE animal_id = ?
                """;

        return executeCountQuery(sql, animalId);
    }

    // Μετρά διαφορετικά ζώα με συγκεκριμένη πάθηση.
    public long countAnimalsWithCondition(String name)
            throws SQLException {

        String sql = """
                SELECT COUNT(DISTINCT animal_id) AS total
                FROM medical_conditions
                WHERE name = ?
                """;

        return executeCountQuery(sql, name);
    }

    // Μετρά όλες τις καταγεγραμμένες παθήσεις.
    public long countAllConditions() throws SQLException {

        String sql = """
                SELECT COUNT(*) AS total
                FROM medical_conditions
                """;

        return executeCountQuery(sql);
    }

    // =====================================================
    // INSERT METHODS
    // =====================================================

    // Καταχωρίζει μια νέα πάθηση.
    public void createMedicalCondition(MedicalCondition condition)
            throws SQLException {

        String sql = """
                INSERT INTO medical_conditions (
                    animal_id,
                    organization_id,
                    veterinarian_id,
                    medical_record_id,
                    recorded_by_user_id,
                    name,
                    description,
                    status,
                    condition_code,
                    diagnosis_status,
                    is_chronic,
                    notes,
                    diagnosis_date,
                    onset_date,
                    resolved_at,
                    observed_at,
                    clinical_context,
                    clinical_priority,
                    clinical_findings,
                    clinical_assessment,
                    clinical_recommendations,
                    clinical_review_status,
                    clinical_source,
                    followup_required,
                    followup_at,
                    veterinary_signoff_at,
                    medical_evidence_ref,
                    medical_case_reference,
                    record_reference,
                    record_source
                )
                VALUES (
                    ?, ?, ?, ?, ?,
                    ?, ?, ?, ?, ?,
                    ?, ?, ?, ?, ?,
                    ?, ?, ?, ?, ?,
                    ?, ?, ?, ?, ?,
                    ?, ?, ?, ?, ?
                )
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(
                             sql,
                             java.sql.Statement.RETURN_GENERATED_KEYS)) {

            setParameters(
                    statement,
                    condition.getAnimalId(),
                    condition.getOrganizationId(),
                    condition.getVeterinarianId(),
                    condition.getMedicalRecordId(),
                    condition.getRecordedByUserId(),
                    condition.getConditionName(),
                    condition.getDescription(),
                    condition.getStatus(),
                    condition.getConditionCode(),
                    condition.getDiagnosisStatus(),
                    condition.getChronic(),
                    condition.getNotes(),
                    condition.getDiagnosisDate(),
                    condition.getOnsetDate(),
                    condition.getResolvedAt(),
                    condition.getObservedAt(),
                    condition.getClinicalContext(),
                    condition.getClinicalPriority(),
                    condition.getClinicalFindings(),
                    condition.getClinicalAssessment(),
                    condition.getClinicalRecommendations(),
                    condition.getClinicalReviewStatus(),
                    condition.getClinicalSource(),
                    condition.getFollowupRequired(),
                    condition.getFollowupAt(),
                    condition.getVeterinarySignoffAt(),
                    condition.getMedicalEvidenceRef(),
                    condition.getMedicalCaseReference(),
                    condition.getRecordReference(),
                    condition.getRecordSource()
            );

            statement.executeUpdate();

            try (ResultSet generatedKeys =
                         statement.getGeneratedKeys()) {

                if (generatedKeys.next()) {

                    condition.setConditionID(
                            generatedKeys.getLong(1));
                }
            }
        }
    }

    // =====================================================
    // UPDATE METHODS
    // =====================================================

    // Ενημερώνει μια υπάρχουσα πάθηση.
    public void updateMedicalCondition(MedicalCondition condition)
            throws SQLException {

        String sql = """
                UPDATE medical_conditions
                SET animal_id = ?,
                    organization_id = ?,
                    veterinarian_id = ?,
                    medical_record_id = ?,
                    recorded_by_user_id = ?,
                    name = ?,
                    description = ?,
                    status = ?,
                    condition_code = ?,
                    diagnosis_status = ?,
                    is_chronic = ?,
                    notes = ?,
                    diagnosis_date = ?,
                    onset_date = ?,
                    resolved_at = ?,
                    observed_at = ?,
                    clinical_context = ?,
                    clinical_priority = ?,
                    clinical_findings = ?,
                    clinical_assessment = ?,
                    clinical_recommendations = ?,
                    clinical_review_status = ?,
                    clinical_source = ?,
                    followup_required = ?,
                    followup_at = ?,
                    veterinary_signoff_at = ?,
                    medical_evidence_ref = ?,
                    medical_case_reference = ?,
                    record_reference = ?,
                    record_source = ?,
                    updated_at = CURRENT_TIMESTAMP
                WHERE medical_conditions_id = ?
                """;

        executeUpdate(
                sql,
                condition.getAnimalId(),
                condition.getOrganizationId(),
                condition.getVeterinarianId(),
                condition.getMedicalRecordId(),
                condition.getRecordedByUserId(),
                condition.getConditionName(),
                condition.getDescription(),
                condition.getStatus(),
                condition.getConditionCode(),
                condition.getDiagnosisStatus(),
                condition.getChronic(),
                condition.getNotes(),
                condition.getDiagnosisDate(),
                condition.getOnsetDate(),
                condition.getResolvedAt(),
                condition.getObservedAt(),
                condition.getClinicalContext(),
                condition.getClinicalPriority(),
                condition.getClinicalFindings(),
                condition.getClinicalAssessment(),
                condition.getClinicalRecommendations(),
                condition.getClinicalReviewStatus(),
                condition.getClinicalSource(),
                condition.getFollowupRequired(),
                condition.getFollowupAt(),
                condition.getVeterinarySignoffAt(),
                condition.getMedicalEvidenceRef(),
                condition.getMedicalCaseReference(),
                condition.getRecordReference(),
                condition.getRecordSource(),
                condition.getConditionID()
        );
    }

    // Σημειώνει ότι μια πάθηση έχει υποχωρήσει.
    public void closeMedicalCondition(long conditionId)
            throws SQLException {

        String sql = """
                UPDATE medical_conditions
                SET status = 'RESOLVED',
                    resolved_at = CURRENT_TIMESTAMP,
                    updated_at = CURRENT_TIMESTAMP
                WHERE medical_conditions_id = ?
                """;

        executeUpdate(sql, conditionId);
    }

    // Ενημερώνει την κατάσταση μιας πάθησης.
    public void updateConditionStatus(
            long conditionId, String status)
            throws SQLException {

        String sql = """
                UPDATE medical_conditions
                SET status = ?,
                    updated_at = CURRENT_TIMESTAMP
                WHERE medical_conditions_id = ?
                """;

        executeUpdate(sql, status, conditionId);
    }

    // Ενημερώνει την ημερομηνία διάγνωσης.
    public void updateDiagnosisDate(
            long conditionId, LocalDate date)
            throws SQLException {

        String sql = """
                UPDATE medical_conditions
                SET diagnosis_date = ?,
                    updated_at = CURRENT_TIMESTAMP
                WHERE medical_conditions_id = ?
                """;

        executeUpdate(sql, date, conditionId);
    }

    // Προσθέτει παρατηρήσεις χωρίς να διαγράφει τις παλιές.
    public void addConditionNotes(
            long conditionId, String notes)
            throws SQLException {

        if (notes == null || notes.isBlank()) {

            throw new IllegalArgumentException(
                    "Notes cannot be empty");
        }

        String sql = """
                UPDATE medical_conditions
                SET notes = CONCAT_WS(
                        CHAR(10),
                        NULLIF(notes, ''),
                        ?
                    ),
                    updated_at = CURRENT_TIMESTAMP
                WHERE medical_conditions_id = ?
                """;

        executeUpdate(sql, notes, conditionId);
    }

    // Ενημερώνει αν μια πάθηση είναι χρόνια.
    public void updateChronicStatus(
            long conditionId, boolean chronic)
            throws SQLException {

        String sql = """
                UPDATE medical_conditions
                SET is_chronic = ?,
                    updated_at = CURRENT_TIMESTAMP
                WHERE medical_conditions_id = ?
                """;

        executeUpdate(sql, chronic, conditionId);
    }

    // Ενημερώνει την κλινική προτεραιότητα.
    public void updateClinicalPriority(
            long conditionId, String priority)
            throws SQLException {

        String sql = """
                UPDATE medical_conditions
                SET clinical_priority = ?,
                    updated_at = CURRENT_TIMESTAMP
                WHERE medical_conditions_id = ?
                """;

        executeUpdate(sql, priority, conditionId);
    }

    // Προγραμματίζει επανεξέταση.
    public void scheduleFollowup(
            long conditionId, LocalDateTime date)
            throws SQLException {

        if (date == null) {

            throw new IllegalArgumentException(
                    "Follow-up date cannot be null");
        }

        String sql = """
                UPDATE medical_conditions
                SET followup_required = TRUE,
                    followup_at = ?,
                    updated_at = CURRENT_TIMESTAMP
                WHERE medical_conditions_id = ?
                """;

        executeUpdate(sql, date, conditionId);
    }

    // Καταγράφει την ημερομηνία κτηνιατρικής έγκρισης.
    public void signOffCondition(long conditionId)
            throws SQLException {

        String sql = """
                UPDATE medical_conditions
                SET veterinary_signoff_at = CURRENT_TIMESTAMP,
                    updated_at = CURRENT_TIMESTAMP
                WHERE medical_conditions_id = ?
                AND veterinarian_id IS NOT NULL
                AND veterinary_signoff_at IS NULL
                """;

        executeUpdate(sql, conditionId);
    }

    // =====================================================
    // DELETE METHODS
    // =====================================================

    // Διαγράφει μια συγκεκριμένη πάθηση.
    public void deleteMedicalCondition(long conditionId)
            throws SQLException {

        String sql = """
                DELETE FROM medical_conditions
                WHERE medical_conditions_id = ?
                """;

        executeUpdate(sql, conditionId);
    }

    // =====================================================
    // QUERY EXECUTION METHODS
    // =====================================================

    // Εκτελεί SELECT queries.
    private List<MedicalCondition> executeQuery(
            String sql, Object... parameters)
            throws SQLException {

        List<MedicalCondition> medicalConditions =
                new ArrayList<>();

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            setParameters(statement, parameters);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                while (resultSet.next()) {

                    MedicalCondition medicalCondition =
                            mapMedicalCondition(resultSet);

                    medicalConditions.add(medicalCondition);
                }
            }
        }

        return medicalConditions;
    }

    // Εκτελεί COUNT queries.
    private long executeCountQuery(
            String sql, Object... parameters)
            throws SQLException {

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            setParameters(statement, parameters);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {

                    return resultSet.getLong("total");
                }
            }
        }

        return 0;
    }

    // Εκτελεί INSERT, UPDATE και DELETE queries.
    private int executeUpdate(
            String sql, Object... parameters)
            throws SQLException {

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            setParameters(statement, parameters);

            int affectedRows = statement.executeUpdate();

            if (affectedRows == 0) {

                throw new SQLException(
                        "No rows affected by the operation");
            }

            return affectedRows;
        }
    }

    // Αντιστοιχίζει τις Java παραμέτρους στα SQL placeholders.
    private void setParameters(
            PreparedStatement statement,
            Object... parameters)
            throws SQLException {

        for (int i = 0; i < parameters.length; i++) {

            Object parameter = parameters[i];

            if (parameter instanceof LocalDate date) {

                statement.setDate(
                        i + 1,
                        Date.valueOf(date));

            } else if (parameter instanceof LocalDateTime dateTime) {

                statement.setTimestamp(
                        i + 1,
                        Timestamp.valueOf(dateTime));

            } else {

                statement.setObject(i + 1, parameter);
            }
        }
    }

    // =====================================================
    // RESULTSET MAPPING
    // =====================================================

    private MedicalCondition mapMedicalCondition(
            ResultSet resultSet) throws SQLException {

        MedicalCondition medicalCondition =
                new MedicalCondition();

        // PRIMARY KEY

        medicalCondition.setConditionID(
                resultSet.getLong("medical_conditions_id"));

        // FOREIGN KEYS

        medicalCondition.setAnimalId(
                getNullableLong(resultSet, "animal_id"));

        medicalCondition.setOrganizationId(
                getNullableLong(resultSet, "organization_id"));

        medicalCondition.setVeterinarianId(
                getNullableLong(resultSet, "veterinarian_id"));

        medicalCondition.setMedicalRecordId(
                getNullableLong(resultSet, "medical_record_id"));

        medicalCondition.setRecordedByUserId(
                getNullableLong(resultSet, "recorded_by_user_id"));

        // VETERINARIAN INFORMATION

        medicalCondition.setVeterinarianName(
                resultSet.getString("veterinarian_name"));

        // BASIC CONDITION INFORMATION

        medicalCondition.setConditionName(
                resultSet.getString("name"));

        medicalCondition.setDescription(
                resultSet.getString("description"));

        medicalCondition.setStatus(
                resultSet.getString("status"));

        medicalCondition.setConditionCode(
                resultSet.getString("condition_code"));

        medicalCondition.setDiagnosisStatus(
                resultSet.getString("diagnosis_status"));

        medicalCondition.setChronic(
                getNullableBoolean(resultSet, "is_chronic"));

        medicalCondition.setNotes(
                resultSet.getString("notes"));

        // DATES

        medicalCondition.setDiagnosisDate(
                getDate(resultSet, "diagnosis_date"));

        medicalCondition.setOnsetDate(
                getDate(resultSet, "onset_date"));

        medicalCondition.setResolvedAt(
                getDateTime(resultSet, "resolved_at"));

        medicalCondition.setObservedAt(
                getDateTime(resultSet, "observed_at"));

        // CLINICAL INFORMATION

        medicalCondition.setClinicalContext(
                resultSet.getString("clinical_context"));

        medicalCondition.setClinicalPriority(
                resultSet.getString("clinical_priority"));

        medicalCondition.setClinicalFindings(
                resultSet.getString("clinical_findings"));

        medicalCondition.setClinicalAssessment(
                resultSet.getString("clinical_assessment"));

        medicalCondition.setClinicalRecommendations(
                resultSet.getString("clinical_recommendations"));

        medicalCondition.setClinicalReviewStatus(
                resultSet.getString("clinical_review_status"));

        medicalCondition.setClinicalSource(
                resultSet.getString("clinical_source"));

        // FOLLOW-UP INFORMATION

        medicalCondition.setFollowupRequired(
                getNullableBoolean(
                        resultSet, "followup_required"));

        medicalCondition.setFollowupAt(
                getDateTime(resultSet, "followup_at"));

        // MEDICAL DOCUMENTATION

        medicalCondition.setVeterinarySignoffAt(
                getDateTime(
                        resultSet, "veterinary_signoff_at"));

        medicalCondition.setMedicalEvidenceRef(
                resultSet.getString("medical_evidence_ref"));

        medicalCondition.setMedicalCaseReference(
                resultSet.getString("medical_case_reference"));

        // AUDIT INFORMATION

        medicalCondition.setRecordReference(
                resultSet.getString("record_reference"));

        medicalCondition.setRecordSource(
                resultSet.getString("record_source"));

        medicalCondition.setCreatedAt(
                getDateTime(resultSet, "created_at"));

        medicalCondition.setUpdatedAt(
                getDateTime(resultSet, "updated_at"));

        return medicalCondition;
    }

    // =====================================================
    // DATA TYPE CONVERSION METHODS
    // =====================================================

    // Διαβάζει αριθμητικά πεδία που επιτρέπουν NULL.
    private Long getNullableLong(
            ResultSet resultSet, String columnName)
            throws SQLException {

        long value = resultSet.getLong(columnName);

        if (resultSet.wasNull()) {
            return null;
        }

        return value;
    }

    // Διαβάζει boolean πεδία που επιτρέπουν NULL.
    private Boolean getNullableBoolean(
            ResultSet resultSet, String columnName)
            throws SQLException {

        boolean value = resultSet.getBoolean(columnName);

        if (resultSet.wasNull()) {
            return null;
        }

        return value;
    }

    // Μετατρέπει SQL DATE σε LocalDate.
    private LocalDate getDate(
            ResultSet resultSet, String columnName)
            throws SQLException {

        Date date = resultSet.getDate(columnName);

        if (date == null) {
            return null;
        }

        return date.toLocalDate();
    }

    // Μετατρέπει SQL DATETIME σε LocalDateTime.
    private LocalDateTime getDateTime(
            ResultSet resultSet, String columnName)
            throws SQLException {

        Timestamp timestamp =
                resultSet.getTimestamp(columnName);

        if (timestamp == null) {
            return null;
        }

        return timestamp.toLocalDateTime();
    }
}
