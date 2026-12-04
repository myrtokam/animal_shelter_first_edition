
package DbEntitiesConnection;

import Model.Health.Allergy;
import Util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AllergyDAO {

    // =====================================================
    // BASE SELECT
    // =====================================================

    private static final String BASE_SELECT = """
            SELECT allergies_id,
                   name,
                   description,
                   status
            FROM allergies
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

    // Επιστρέφει όλες τις καταγεγραμμένες αλλεργίες.
    public List<Allergy> getAllAllergies()
            throws SQLException {

        String sql = BASE_SELECT + """
                ORDER BY allergies_id
                """;

        return executeQuery(sql);
    }

    // Διατηρείται για συμβατότητα με την υπάρχουσα Main.
    public List<Allergy> getAlergies()
            throws SQLException {

        return getAllAllergies();
    }

    // Επιστρέφει μία συγκεκριμένη αλλεργία βάσει ID.
    public Allergy getAllergyById(long allergyId)
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE allergies_id = ?
                """;

        List<Allergy> allergies =
                executeQuery(sql, allergyId);

        if (allergies.isEmpty()) {
            return null;
        }

        return allergies.get(0);
    }

    // Αναζητά αλλεργίες βάσει ονόματος.
    public List<Allergy> getAllergiesByName(String name)
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE name LIKE ?
                ORDER BY name
                """;

        return executeQuery(sql, "%" + name + "%");
    }

    // Αναζητά αλλεργίες βάσει περιγραφής.
    public List<Allergy> getAllergiesByDescription(
            String description) throws SQLException {

        String sql = BASE_SELECT + """
                WHERE description LIKE ?
                ORDER BY name
                """;

        return executeQuery(
                sql, "%" + description + "%");
    }

    // Αναζητά αλλεργίες βάσει κατάστασης.
    public List<Allergy> getAllergiesByStatus(String status)
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE status = ?
                ORDER BY name
                """;

        return executeQuery(sql, status);
    }

    // Επιστρέφει τις ενεργές αλλεργίες.
    public List<Allergy> getActiveAllergies()
            throws SQLException {

        return getAllergiesByStatus("ACTIVE");
    }

    // Επιστρέφει τις ανενεργές αλλεργίες.
    public List<Allergy> getInactiveAllergies()
            throws SQLException {

        return getAllergiesByStatus("INACTIVE");
    }

    // Επιστρέφει τις αλλεργίες που εκκρεμούν.
    public List<Allergy> getPendingAllergies()
            throws SQLException {

        return getAllergiesByStatus("PENDING");
    }

    // Επιστρέφει τις αλλεργίες υπό αξιολόγηση.
    public List<Allergy> getAllergiesInReview()
            throws SQLException {

        return getAllergiesByStatus("IN_REVIEW");
    }

    // Επιστρέφει τις ολοκληρωμένες εγγραφές.
    public List<Allergy> getCompletedAllergies()
            throws SQLException {

        return getAllergiesByStatus("COMPLETED");
    }

    // Ελέγχει εάν υπάρχει συγκεκριμένη αλλεργία.
    public boolean allergyExists(long allergyId)
            throws SQLException {

        String sql = """
                SELECT COUNT(*) AS total
                FROM allergies
                WHERE allergies_id = ?
                """;

        return executeCountQuery(sql, allergyId) > 0;
    }

    // Ελέγχει εάν υπάρχει αλλεργία με συγκεκριμένο όνομα.
    public boolean allergyNameExists(String name)
            throws SQLException {

        String sql = """
                SELECT COUNT(*) AS total
                FROM allergies
                WHERE name = ?
                """;

        return executeCountQuery(sql, name) > 0;
    }

    // =====================================================
    // COUNT METHODS
    // =====================================================

    // Μετρά όλες τις καταγεγραμμένες αλλεργίες.
    public long countAllAllergies()
            throws SQLException {

        String sql = """
                SELECT COUNT(*) AS total
                FROM allergies
                """;

        return executeCountQuery(sql);
    }

    // Μετρά αλλεργίες βάσει κατάστασης.
    public long countAllergiesByStatus(String status)
            throws SQLException {

        String sql = """
                SELECT COUNT(*) AS total
                FROM allergies
                WHERE status = ?
                """;

        return executeCountQuery(sql, status);
    }

    // Μετρά τις ενεργές αλλεργίες.
    public long countActiveAllergies()
            throws SQLException {

        return countAllergiesByStatus("ACTIVE");
    }

    // Μετρά τις ανενεργές αλλεργίες.
    public long countInactiveAllergies()
            throws SQLException {

        return countAllergiesByStatus("INACTIVE");
    }

    // =====================================================
    // INSERT METHODS
    // =====================================================

    // Καταχωρίζει μια νέα αλλεργία.
    public void createAllergy(Allergy allergy)
            throws SQLException {

        if (allergy == null) {
            throw new IllegalArgumentException(
                    "Allergy cannot be null");
        }

        validateName(allergy.getName());

        String sql = """
                INSERT INTO allergies (
                    name,
                    description,
                    status
                )
                VALUES (?, ?, ?)
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(
                             sql,
                             Statement.RETURN_GENERATED_KEYS)) {

            setParameters(
                    statement,
                    allergy.getName(),
                    allergy.getDescription(),
                    allergy.getStatus()
            );

            statement.executeUpdate();

            try (ResultSet generatedKeys =
                         statement.getGeneratedKeys()) {

                if (generatedKeys.next()) {

                    allergy.setAllergyId(
                            generatedKeys.getLong(1));
                }
            }
        }
    }

    // =====================================================
    // UPDATE METHODS
    // =====================================================

    // Ενημερώνει όλα τα στοιχεία μιας αλλεργίας.
    public void updateAllergy(Allergy allergy)
            throws SQLException {

        if (allergy == null) {
            throw new IllegalArgumentException(
                    "Allergy cannot be null");
        }

        validateName(allergy.getName());

        String sql = """
                UPDATE allergies
                SET name = ?,
                    description = ?,
                    status = ?
                WHERE allergies_id = ?
                """;

        executeUpdate(
                sql,
                allergy.getName(),
                allergy.getDescription(),
                allergy.getStatus(),
                allergy.getAllergyId()
        );
    }

    // Ενημερώνει το όνομα μιας αλλεργίας.
    public void updateAllergyName(
            long allergyId, String name)
            throws SQLException {

        validateName(name);

        String sql = """
                UPDATE allergies
                SET name = ?
                WHERE allergies_id = ?
                """;

        executeUpdate(sql, name, allergyId);
    }

    // Ενημερώνει την περιγραφή μιας αλλεργίας.
    public void updateAllergyDescription(
            long allergyId, String description)
            throws SQLException {

        String sql = """
                UPDATE allergies
                SET description = ?
                WHERE allergies_id = ?
                """;

        executeUpdate(sql, description, allergyId);
    }

    // Ενημερώνει την κατάσταση μιας αλλεργίας.
    public void updateAllergyStatus(
            long allergyId, String status)
            throws SQLException {

        if (status == null || status.isBlank()) {

            throw new IllegalArgumentException(
                    "Status cannot be empty");
        }

        String sql = """
                UPDATE allergies
                SET status = ?
                WHERE allergies_id = ?
                """;

        executeUpdate(sql, status, allergyId);
    }

    // Ενεργοποιεί μια εγγραφή αλλεργίας.
    public void activateAllergy(long allergyId)
            throws SQLException {

        updateAllergyStatus(allergyId, "ACTIVE");
    }

    // Απενεργοποιεί μια εγγραφή χωρίς να τη διαγράψει.
    public void deactivateAllergy(long allergyId)
            throws SQLException {

        updateAllergyStatus(allergyId, "INACTIVE");
    }

    // Θέτει μια εγγραφή σε εκκρεμότητα.
    public void setAllergyPending(long allergyId)
            throws SQLException {

        updateAllergyStatus(allergyId, "PENDING");
    }

    // Θέτει μια εγγραφή υπό αξιολόγηση.
    public void setAllergyInReview(long allergyId)
            throws SQLException {

        updateAllergyStatus(allergyId, "IN_REVIEW");
    }

    // =====================================================
    // DELETE METHODS
    // =====================================================

    // Διαγράφει οριστικά μια αλλεργία.
    public void deleteAllergy(long allergyId)
            throws SQLException {

        String sql = """
                DELETE FROM allergies
                WHERE allergies_id = ?
                """;

        executeUpdate(sql, allergyId);
    }

    // =====================================================
    // QUERY EXECUTION METHODS
    // =====================================================

    private List<Allergy> executeQuery(
            String sql, Object... parameters)
            throws SQLException {

        List<Allergy> allergies = new ArrayList<>();

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            setParameters(statement, parameters);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                while (resultSet.next()) {

                    Allergy allergy =
                            mapAllergy(resultSet);

                    allergies.add(allergy);
                }
            }
        }

        return allergies;
    }

    // Εκτελεί queries καταμέτρησης.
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

    // Αντιστοιχίζει τις παραμέτρους στα SQL placeholders.
    private void setParameters(
            PreparedStatement statement,
            Object... parameters)
            throws SQLException {

        for (int i = 0; i < parameters.length; i++) {

            statement.setObject(i + 1, parameters[i]);
        }
    }

    // =====================================================
    // RESULTSET MAPPING
    // =====================================================

    private Allergy mapAllergy(ResultSet resultSet)
            throws SQLException {

        Allergy allergy = new Allergy();

        allergy.setAllergyId(
                resultSet.getLong("allergies_id"));

        allergy.setName(
                resultSet.getString("name"));

        allergy.setDescription(
                resultSet.getString("description"));

        allergy.setStatus(
                resultSet.getString("status"));

        return allergy;
    }

    // =====================================================
    // INPUT VALIDATION
    // =====================================================

    private void validateName(String name) {

        if (name == null || name.isBlank()) {

            throw new IllegalArgumentException(
                    "Allergy name cannot be empty");
        }
    }
}
