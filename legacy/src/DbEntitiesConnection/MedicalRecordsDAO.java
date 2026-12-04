
package DbEntitiesConnection;

import Model.Health.MedicalRecords;
import Util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicalRecordsDAO {

    // =====================================================
    // BASE SELECT
    // =====================================================

    private static final String BASE_SELECT = """
            SELECT medical_records_id,
                   name,
                   description,
                   status,
                   organization_id,
                   animal_id,
                   created_at,
                   updated_at,
                   clinical_record_number,
                   record_opened_at,
                   record_closed_at,
                   primary_veterinarian_id,
                   clinical_summary,
                   active_problem_summary,
                   medication_summary,
                   allergy_summary,
                   clinical_confidentiality_level,
                   last_clinical_review_at,
                   veterinary_signoff_at,
                   medical_evidence_ref,
                   medical_case_reference,
                   clinical_context,
                   clinical_priority,
                   observed_at
            FROM medical_records
            """;

    // =====================================================
    // DATABASE CONNECTION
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

    // Επιστρέφει όλους τους ιατρικούς φακέλους.
    public List<MedicalRecords> getMedicalRecords()
            throws SQLException {

        String sql = BASE_SELECT + """
                ORDER BY medical_records_id
                """;

        return executeQuery(sql);
    }

    // Εναλλακτική ονομασία για κοινή αρχιτεκτονική.
    public List<MedicalRecords> getAllMedicalRecords()
            throws SQLException {

        return getMedicalRecords();
    }

    // Επιστρέφει συγκεκριμένο ιατρικό φάκελο.
    public MedicalRecords getMedicalRecordById(long recordId)
            throws SQLException {

        validateId(recordId);

        String sql = BASE_SELECT + """
                WHERE medical_records_id = ?
                """;

        List<MedicalRecords> records =
                executeQuery(sql, recordId);

        return records.isEmpty() ? null : records.get(0);
    }

    // Επιστρέφει όλους τους φακέλους ενός ζώου.
    public List<MedicalRecords> getMedicalRecordsByAnimalId(
            long animalId) throws SQLException {

        validateId(animalId);

        String sql = BASE_SELECT + """
                WHERE animal_id = ?
                ORDER BY medical_records_id
                """;

        return executeQuery(sql, animalId);
    }

    // Αναζητά ιατρικούς φακέλους βάσει ονόματος.
    public List<MedicalRecords> getMedicalRecordsByName(
            String name) throws SQLException {

        validateText(name, "Record name");

        String sql = BASE_SELECT + """
                WHERE name LIKE ?
                ORDER BY name
                """;

        return executeQuery(sql, "%" + name + "%");
    }

    // Αναζητά ιατρικούς φακέλους βάσει κατάστασης.
    public List<MedicalRecords> getMedicalRecordsByStatus(
            String status) throws SQLException {

        validateText(status, "Status");

        String sql = BASE_SELECT + """
                WHERE status = ?
                ORDER BY medical_records_id
                """;

        return executeQuery(sql, status);
    }

    // Αναζητά φακέλους βάσει ζώου και κατάστασης.
    public List<MedicalRecords> getMedicalRecordsByAnimalAndStatus(
            long animalId, String status)
            throws SQLException {

        validateId(animalId);
        validateText(status, "Status");

        String sql = BASE_SELECT + """
                WHERE animal_id = ?
                AND status = ?
                ORDER BY medical_records_id
                """;

        return executeQuery(sql, animalId, status);
    }

    // Επιστρέφει τους ενεργούς ιατρικούς φακέλους.
    public List<MedicalRecords> getActiveMedicalRecords()
            throws SQLException {

        return getMedicalRecordsByStatus("ACTIVE");
    }

    // Επιστρέφει τους ανενεργούς ιατρικούς φακέλους.
    public List<MedicalRecords> getInactiveMedicalRecords()
            throws SQLException {

        return getMedicalRecordsByStatus("INACTIVE");
    }

    // Επιστρέφει τους φακέλους που εκκρεμούν.
    public List<MedicalRecords> getPendingMedicalRecords()
            throws SQLException {

        return getMedicalRecordsByStatus("PENDING");
    }

    // Επιστρέφει τους ολοκληρωμένους φακέλους.
    public List<MedicalRecords> getCompletedMedicalRecords()
            throws SQLException {

        return getMedicalRecordsByStatus("COMPLETED");
    }

    // Επιστρέφει τους φακέλους υπό αξιολόγηση.
    public List<MedicalRecords> getMedicalRecordsInReview()
            throws SQLException {

        return getMedicalRecordsByStatus("IN_REVIEW");
    }

    // Επιστρέφει τους αρχειοθετημένους φακέλους.
    public List<MedicalRecords> getArchivedMedicalRecords()
            throws SQLException {

        return getMedicalRecordsByStatus("ARCHIVED");
    }

    // Επιστρέφει τους ενεργούς φακέλους ενός ζώου.
    public List<MedicalRecords> getActiveMedicalRecordsByAnimal(
            long animalId) throws SQLException {

        return getMedicalRecordsByAnimalAndStatus(
                animalId, "ACTIVE");
    }

    // Επιστρέφει τους ολοκληρωμένους φακέλους ενός ζώου.
    public List<MedicalRecords> getCompletedMedicalRecordsByAnimal(
            long animalId) throws SQLException {

        return getMedicalRecordsByAnimalAndStatus(
                animalId, "COMPLETED");
    }

    // Επιστρέφει φακέλους χωρίς συσχετισμένο ζώο.
    public List<MedicalRecords> getMedicalRecordsWithoutAnimal()
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE animal_id IS NULL
                ORDER BY medical_records_id
                """;

        return executeQuery(sql);
    }

    // Επιστρέφει φακέλους χωρίς καταγεγραμμένη κατάσταση.
    public List<MedicalRecords> getMedicalRecordsWithoutStatus()
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE status IS NULL
                OR TRIM(status) = ''
                ORDER BY medical_records_id
                """;

        return executeQuery(sql);
    }

    // Επιστρέφει φακέλους χωρίς καταγεγραμμένο όνομα.
    public List<MedicalRecords> getMedicalRecordsWithoutName()
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE name IS NULL
                OR TRIM(name) = ''
                ORDER BY medical_records_id
                """;

        return executeQuery(sql);
    }

    // Ανάκτηση ιατρικών φακέλων με pagination.
    public List<MedicalRecords> getMedicalRecordsPaginated(
            int limit, int offset) throws SQLException {

        if (limit <= 0 || limit > 1000 || offset < 0) {

            throw new IllegalArgumentException(
                    "Limit must be 1-1000 and offset >= 0");
        }

        String sql = BASE_SELECT + """
                ORDER BY medical_records_id
                LIMIT ? OFFSET ?
                """;

        return executeQuery(sql, limit, offset);
    }

    // =====================================================
    // EXISTENCE CHECKS
    // =====================================================

    // Ελέγχει εάν υπάρχει συγκεκριμένος φάκελος.
    public boolean medicalRecordExists(long recordId)
            throws SQLException {

        validateId(recordId);

        String sql = """
                SELECT COUNT(*) AS total
                FROM medical_records
                WHERE medical_records_id = ?
                """;

        return executeCountQuery(sql, recordId) > 0;
    }

    // Ελέγχει εάν ένα ζώο διαθέτει ιατρικό φάκελο.
    public boolean animalHasMedicalRecords(long animalId)
            throws SQLException {

        return countMedicalRecordsByAnimal(animalId) > 0;
    }

    // Ελέγχει εάν ένα ζώο διαθέτει ενεργό φάκελο.
    public boolean animalHasActiveMedicalRecords(long animalId)
            throws SQLException {

        validateId(animalId);

        String sql = """
                SELECT COUNT(*) AS total
                FROM medical_records
                WHERE animal_id = ?
                AND status = ?
                """;

        return executeCountQuery(
                sql, animalId, "ACTIVE") > 0;
    }

    // =====================================================
    // COUNT METHODS
    // =====================================================

    // Μετρά όλους τους ιατρικούς φακέλους.
    public long countMedicalRecords()
            throws SQLException {

        String sql = """
                SELECT COUNT(*) AS total
                FROM medical_records
                """;

        return executeCountQuery(sql);
    }

    // Μετρά τους φακέλους ενός ζώου.
    public long countMedicalRecordsByAnimal(long animalId)
            throws SQLException {

        validateId(animalId);

        String sql = """
                SELECT COUNT(*) AS total
                FROM medical_records
                WHERE animal_id = ?
                """;

        return executeCountQuery(sql, animalId);
    }

    // Μετρά φακέλους βάσει κατάστασης.
    public long countMedicalRecordsByStatus(String status)
            throws SQLException {

        validateText(status, "Status");

        String sql = """
                SELECT COUNT(*) AS total
                FROM medical_records
                WHERE status = ?
                """;

        return executeCountQuery(sql, status);
    }

    // Μετρά τους ενεργούς φακέλους.
    public long countActiveMedicalRecords()
            throws SQLException {

        return countMedicalRecordsByStatus("ACTIVE");
    }

    // Μετρά τους ολοκληρωμένους φακέλους.
    public long countCompletedMedicalRecords()
            throws SQLException {

        return countMedicalRecordsByStatus("COMPLETED");
    }

    // Μετρά τους φακέλους που εκκρεμούν.
    public long countPendingMedicalRecords()
            throws SQLException {

        return countMedicalRecordsByStatus("PENDING");
    }

    // Μετρά τους αρχειοθετημένους φακέλους.
    public long countArchivedMedicalRecords()
            throws SQLException {

        return countMedicalRecordsByStatus("ARCHIVED");
    }

    // Μετρά τους φακέλους χωρίς συσχετισμένο ζώο.
    public long countMedicalRecordsWithoutAnimal()
            throws SQLException {

        String sql = """
                SELECT COUNT(*) AS total
                FROM medical_records
                WHERE animal_id IS NULL
                """;

        return executeCountQuery(sql);
    }

    // Μετρά πόσα διαφορετικά ζώα έχουν ιατρικό φάκελο.
    public long countAnimalsWithMedicalRecords()
            throws SQLException {

        String sql = """
                SELECT COUNT(DISTINCT animal_id) AS total
                FROM medical_records
                """;

        return executeCountQuery(sql);
    }

    // =====================================================
    // INSERT METHODS
    // =====================================================

    // Δημιουργεί νέο ιατρικό φάκελο.
    public long createMedicalRecord(MedicalRecords record)
            throws SQLException {

        validateRecord(record);

        String sql = """
                INSERT INTO medical_records (
                    name,
                    description,
                    status,
                    organization_id,
                    animal_id,
                    clinical_record_number,
                    record_opened_at,
                    record_closed_at,
                    primary_veterinarian_id,
                    clinical_summary,
                    active_problem_summary,
                    medication_summary,
                    allergy_summary,
                    clinical_confidentiality_level,
                    last_clinical_review_at,
                    veterinary_signoff_at,
                    medical_evidence_ref,
                    medical_case_reference,
                    clinical_context,
                    clinical_priority,
                    observed_at
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(
                             sql,
                             Statement.RETURN_GENERATED_KEYS)) {

            setMedicalRecordParameters(statement, record);

            int rows = statement.executeUpdate();

            if (rows != 1) {

                throw new SQLException(
                        "Medical record insertion failed");
            }

            try (ResultSet keys =
                         statement.getGeneratedKeys()) {

                if (keys.next()) {

                    long id = keys.getLong(1);

                    record.setMedicalRecordsId(id);

                    return id;
                }
            }

            throw new SQLException(
                    "Generated medical record ID not found");
        }
    }

    // =====================================================
    // UPDATE METHODS
    // =====================================================

    // Ενημερώνει τα βασικά στοιχεία ενός φακέλου.
    public boolean updateMedicalRecord(MedicalRecords record)
            throws SQLException {

        validateRecord(record);
        validateId(record.getMedicalRecordsId());

        String sql = """
                UPDATE medical_records
                SET name = ?,
                    description = ?,
                    status = ?,
                    organization_id = ?,
                    animal_id = ?,
                    clinical_record_number = ?,
                    record_opened_at = ?,
                    record_closed_at = ?,
                    primary_veterinarian_id = ?,
                    clinical_summary = ?,
                    active_problem_summary = ?,
                    medication_summary = ?,
                    allergy_summary = ?,
                    clinical_confidentiality_level = ?,
                    last_clinical_review_at = ?,
                    veterinary_signoff_at = ?,
                    medical_evidence_ref = ?,
                    medical_case_reference = ?,
                    clinical_context = ?,
                    clinical_priority = ?,
                    observed_at = ?
                WHERE medical_records_id = ?
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            setMedicalRecordParameters(statement, record);

            statement.setLong(22, record.getMedicalRecordsId());

            return statement.executeUpdate() == 1;
        }
    }

    // Ενημερώνει το όνομα του φακέλου.
    public boolean updateMedicalRecordName(
            long recordId, String name)
            throws SQLException {

        validateId(recordId);
        validateText(name, "Record name");

        String sql = """
                UPDATE medical_records
                SET name = ?
                WHERE medical_records_id = ?
                """;

        return executeUpdate(sql, name, recordId) == 1;
    }

    // Ενημερώνει την κατάσταση του φακέλου.
    public boolean updateMedicalRecordStatus(
            long recordId, String status)
            throws SQLException {

        validateId(recordId);
        validateText(status, "Status");

        String sql = """
                UPDATE medical_records
                SET status = ?
                WHERE medical_records_id = ?
                """;

        return executeUpdate(sql, status, recordId) == 1;
    }

    // Συσχετίζει τον φάκελο με συγκεκριμένο ζώο.
    public boolean assignMedicalRecordToAnimal(
            long recordId, long animalId)
            throws SQLException {

        validateId(recordId);
        validateId(animalId);

        String sql = """
                UPDATE medical_records
                SET animal_id = ?
                WHERE medical_records_id = ?
                """;

        return executeUpdate(
                sql, animalId, recordId) == 1;
    }

    // Αφαιρεί τη συσχέτιση με το ζώο.
    public boolean removeAnimalFromMedicalRecord(
            long recordId) throws SQLException {

        validateId(recordId);

        String sql = """
                UPDATE medical_records
                SET animal_id = NULL
                WHERE medical_records_id = ?
                """;

        return executeUpdate(sql, recordId) == 1;
    }

    // Ενεργοποιεί έναν ιατρικό φάκελο.
    public boolean activateMedicalRecord(long recordId)
            throws SQLException {

        return updateMedicalRecordStatus(
                recordId, "ACTIVE");
    }

    // Απενεργοποιεί έναν ιατρικό φάκελο.
    public boolean deactivateMedicalRecord(long recordId)
            throws SQLException {

        return updateMedicalRecordStatus(
                recordId, "INACTIVE");
    }

    // Σημειώνει έναν φάκελο ως ολοκληρωμένο.
    public boolean completeMedicalRecord(long recordId)
            throws SQLException {

        return updateMedicalRecordStatus(
                recordId, "COMPLETED");
    }

    // Θέτει έναν φάκελο σε εκκρεμότητα.
    public boolean setMedicalRecordPending(long recordId)
            throws SQLException {

        return updateMedicalRecordStatus(
                recordId, "PENDING");
    }

    // Θέτει έναν φάκελο υπό αξιολόγηση.
    public boolean setMedicalRecordInReview(long recordId)
            throws SQLException {

        return updateMedicalRecordStatus(
                recordId, "IN_REVIEW");
    }

    // Αρχειοθετεί έναν φάκελο χωρίς να τον διαγράψει.
    public boolean archiveMedicalRecord(long recordId)
            throws SQLException {

        return updateMedicalRecordStatus(
                recordId, "ARCHIVED");
    }

    // =====================================================
    // DELETE METHODS
    // =====================================================

    // Διαγράφει οριστικά έναν ιατρικό φάκελο.
    public boolean deleteMedicalRecord(long recordId)
            throws SQLException {

        validateId(recordId);

        String sql = """
                DELETE FROM medical_records
                WHERE medical_records_id = ?
                """;

        return executeUpdate(sql, recordId) == 1;
    }

    // =====================================================
    // QUERY EXECUTION METHODS
    // =====================================================

    // Εκτελεί SELECT queries.
    private List<MedicalRecords> executeQuery(
            String sql, Object... parameters)
            throws SQLException {

        List<MedicalRecords> records = new ArrayList<>();

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            setParameters(statement, parameters);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                while (resultSet.next()) {

                    MedicalRecords record =
                            mapMedicalRecord(resultSet);

                    records.add(record);
                }
            }
        }

        return records;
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

    // Εκτελεί UPDATE και DELETE queries.
    private int executeUpdate(
            String sql, Object... parameters)
            throws SQLException {

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            setParameters(statement, parameters);

            return statement.executeUpdate();
        }
    }

    // =====================================================
    // PREPARED STATEMENT PARAMETERS
    // =====================================================

    private void setParameters(
            PreparedStatement statement,
            Object... parameters)
            throws SQLException {

        for (int i = 0; i < parameters.length; i++) {

            statement.setObject(i + 1, parameters[i]);
        }
    }

    // Διαχειρίζεται foreign keys που επιτρέπουν NULL.
    private void setMedicalRecordParameters(PreparedStatement statement, MedicalRecords record) throws SQLException {
        statement.setObject(1, record.getName());
        statement.setObject(2, record.getDescription());
        statement.setObject(3, record.getStatus());
        setNullableId(statement, 4, record.getOrganizationId());
        setNullableId(statement, 5, record.getAnimalId());
        statement.setObject(6, record.getClinicalRecordNumber());
        statement.setObject(7, record.getRecordOpenedAt());
        statement.setObject(8, record.getRecordClosedAt());
        setNullableId(statement, 9, record.getPrimaryVeterinarianId());
        statement.setObject(10, record.getClinicalSummary());
        statement.setObject(11, record.getActiveProblemSummary());
        statement.setObject(12, record.getMedicationSummary());
        statement.setObject(13, record.getAllergySummary());
        statement.setObject(14, record.getClinicalConfidentialityLevel());
        statement.setObject(15, record.getLastClinicalReviewAt());
        statement.setObject(16, record.getVeterinarySignoffAt());
        statement.setObject(17, record.getMedicalEvidenceRef());
        statement.setObject(18, record.getMedicalCaseReference());
        statement.setObject(19, record.getClinicalContext());
        statement.setObject(20, record.getClinicalPriority());
        statement.setObject(21, record.getObservedAt());
    }

    private void setNullableId(
            PreparedStatement statement,
            int index,
            Long id) throws SQLException {

        if (id == null) {

            statement.setNull(index, Types.BIGINT);

        } else {

            validateId(id);

            statement.setLong(index, id);
        }
    }

    // =====================================================
    // RESULTSET MAPPING
    // =====================================================

    // Μετατρέπει μια εγγραφή της MySQL σε Java object.
    private MedicalRecords mapMedicalRecord(ResultSet resultSet) throws SQLException {
        MedicalRecords record = new MedicalRecords();
        record.setMedicalRecordsId(resultSet.getLong("medical_records_id"));
        record.setName(resultSet.getString("name"));
        record.setDescription(resultSet.getString("description"));
        record.setStatus(resultSet.getString("status"));
        record.setOrganizationId(resultSet.getObject("organization_id", Long.class));
        record.setAnimalId(resultSet.getObject("animal_id", Long.class));
        record.setCreatedAt(resultSet.getObject("created_at", java.time.LocalDateTime.class));
        record.setUpdatedAt(resultSet.getObject("updated_at", java.time.LocalDateTime.class));
        record.setClinicalRecordNumber(resultSet.getString("clinical_record_number"));
        record.setRecordOpenedAt(resultSet.getObject("record_opened_at", java.time.LocalDateTime.class));
        record.setRecordClosedAt(resultSet.getObject("record_closed_at", java.time.LocalDateTime.class));
        record.setPrimaryVeterinarianId(resultSet.getObject("primary_veterinarian_id", Long.class));
        record.setClinicalSummary(resultSet.getString("clinical_summary"));
        record.setActiveProblemSummary(resultSet.getString("active_problem_summary"));
        record.setMedicationSummary(resultSet.getString("medication_summary"));
        record.setAllergySummary(resultSet.getString("allergy_summary"));
        record.setClinicalConfidentialityLevel(resultSet.getString("clinical_confidentiality_level"));
        record.setLastClinicalReviewAt(resultSet.getObject("last_clinical_review_at", java.time.LocalDateTime.class));
        record.setVeterinarySignoffAt(resultSet.getObject("veterinary_signoff_at", java.time.LocalDateTime.class));
        record.setMedicalEvidenceRef(resultSet.getString("medical_evidence_ref"));
        record.setMedicalCaseReference(resultSet.getString("medical_case_reference"));
        record.setClinicalContext(resultSet.getString("clinical_context"));
        record.setClinicalPriority(resultSet.getString("clinical_priority"));
        record.setObservedAt(resultSet.getObject("observed_at", java.time.LocalDateTime.class));
        return record;
    }

    // =====================================================
    // INPUT VALIDATION
    // =====================================================

    private void validateRecord(MedicalRecords record) {

        if (record == null) {

            throw new IllegalArgumentException(
                    "Medical record cannot be null");
        }

        validateText(record.getName(), "Record name");
        validateText(record.getStatus(), "Status");
    }

    private void validateId(long id) {

        if (id <= 0) {

            throw new IllegalArgumentException(
                    "ID must be greater than zero");
        }
    }

    private void validateText(
            String value, String fieldName) {

        if (value == null || value.isBlank()) {

            throw new IllegalArgumentException(
                    fieldName + " cannot be empty");
        }
    }
}

