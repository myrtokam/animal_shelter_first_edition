
package DbEntitiesConnection;

import Model.Health.Animals;
import Util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnimalDAO {

    // =====================================================
    // BASE SELECT
    // =====================================================

    private static final String BASE_SELECT = """
            SELECT animals_id,
                   name,
                   sex,
                   microchip_number,
                   color,
                   species_id,
                   breed_id,
                   organization_id,
                   special_needs_summary
            FROM animals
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

    // Επιστρέφει όλα τα καταγεγραμμένα ζώα.
    public List<Animals> getAnimals() throws SQLException {

        String sql = BASE_SELECT + """
                ORDER BY animals_id
                """;

        return executeQuery(sql);
    }

    // Εναλλακτική ονομασία για κοινή αρχιτεκτονική.
    public List<Animals> getAllAnimals() throws SQLException {

        return getAnimals();
    }

    // Επιστρέφει ένα ζώο βάσει ID.
    public Animals getAnimalById(long animalId)
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE animals_id = ?
                """;

        List<Animals> animals =
                executeQuery(sql, animalId);

        return animals.isEmpty() ? null : animals.get(0);
    }

    // Αναζητά ζώο βάσει microchip.
    public Animals getAnimalByMicrochip(String microchip)
            throws SQLException {

        validateText(microchip, "Microchip");

        String sql = BASE_SELECT + """
                WHERE microchip_number = ?
                ORDER BY animals_id
                LIMIT 1
                """;

        List<Animals> animals =
                executeQuery(sql, microchip);

        return animals.isEmpty() ? null : animals.get(0);
    }

    // Αναζητά ζώα βάσει ονόματος.
    public List<Animals> getAnimalsByName(String name)
            throws SQLException {

        validateText(name, "Name");

        String sql = BASE_SELECT + """
                WHERE name LIKE ?
                ORDER BY name
                """;

        return executeQuery(sql, "%" + name + "%");
    }

    // Αναζητά ζώα βάσει φύλου.
    public List<Animals> getAnimalsBySex(String sex)
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE sex = ?
                ORDER BY animals_id
                """;

        return executeQuery(sql, sex);
    }

    // Αναζητά ζώα βάσει χρώματος.
    public List<Animals> getAnimalsByColor(String color)
            throws SQLException {

        validateText(color, "Color");

        String sql = BASE_SELECT + """
                WHERE color LIKE ?
                ORDER BY animals_id
                """;

        return executeQuery(sql, "%" + color + "%");
    }

    // Αναζητά ζώα βάσει είδους.
    public List<Animals> getAnimalsBySpecies(long speciesId)
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE species_id = ?
                ORDER BY animals_id
                """;

        return executeQuery(sql, speciesId);
    }

    // Αναζητά ζώα βάσει φυλής.
    public List<Animals> getAnimalsByBreed(long breedId)
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE breed_id = ?
                ORDER BY animals_id
                """;

        return executeQuery(sql, breedId);
    }

    // Αναζητά ζώα συγκεκριμένου οργανισμού.
    public List<Animals> getAnimalsByOrganization(
            long organizationId) throws SQLException {

        String sql = BASE_SELECT + """
                WHERE organization_id = ?
                ORDER BY animals_id
                """;

        return executeQuery(sql, organizationId);
    }

    // Αναζητά ζώα βάσει είδους και φυλής.
    public List<Animals> getAnimalsBySpeciesAndBreed(
            long speciesId, long breedId)
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE species_id = ?
                AND breed_id = ?
                ORDER BY animals_id
                """;

        return executeQuery(sql, speciesId, breedId);
    }

    // Επιστρέφει ζώα με καταγεγραμμένο microchip.
    public List<Animals> getAnimalsWithMicrochip()
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE microchip_number IS NOT NULL
                AND TRIM(microchip_number) <> ''
                ORDER BY animals_id
                """;

        return executeQuery(sql);
    }

    // Επιστρέφει ζώα χωρίς καταγεγραμμένο microchip.
    public List<Animals> getAnimalsWithoutMicrochip()
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE microchip_number IS NULL
                OR TRIM(microchip_number) = ''
                ORDER BY animals_id
                """;

        return executeQuery(sql);
    }

    // Επιστρέφει ζώα με καταγεγραμμένες ειδικές ανάγκες.
    public List<Animals> getAnimalsWithSpecialNeeds()
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE special_needs_summary IS NOT NULL
                AND TRIM(special_needs_summary) <> ''
                ORDER BY animals_id
                """;

        return executeQuery(sql);
    }

    // Αναζητά συγκεκριμένες ειδικές ανάγκες.
    public List<Animals> getAnimalsBySpecialNeeds(
            String specialNeeds) throws SQLException {

        validateText(specialNeeds, "Special needs");

        String sql = BASE_SELECT + """
                WHERE special_needs_summary LIKE ?
                ORDER BY animals_id
                """;

        return executeQuery(
                sql, "%" + specialNeeds + "%");
    }

    // Επιστρέφει ζώα χωρίς συσχετισμένο οργανισμό.
    public List<Animals> getAnimalsWithoutOrganization()
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE organization_id IS NULL
                ORDER BY animals_id
                """;

        return executeQuery(sql);
    }

    // Επιστρέφει ζώα χωρίς καταγεγραμμένη φυλή.
    public List<Animals> getAnimalsWithoutBreed()
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE breed_id IS NULL
                ORDER BY animals_id
                """;

        return executeQuery(sql);
    }

    // Επιστρέφει ζώα χωρίς καταγεγραμμένο είδος.
    public List<Animals> getAnimalsWithoutSpecies()
            throws SQLException {

        String sql = BASE_SELECT + """
                WHERE species_id IS NULL
                ORDER BY animals_id
                """;

        return executeQuery(sql);
    }

    // Ανάκτηση ζώων με pagination.
    public List<Animals> getAnimalsPaginated(
            int limit, int offset) throws SQLException {

        if (limit <= 0 || limit > 1000 || offset < 0) {

            throw new IllegalArgumentException(
                    "Limit must be 1-1000 and offset >= 0");
        }

        String sql = BASE_SELECT + """
                ORDER BY animals_id
                LIMIT ? OFFSET ?
                """;

        return executeQuery(sql, limit, offset);
    }

    // =====================================================
    // EXISTENCE CHECKS
    // =====================================================

    // Ελέγχει εάν υπάρχει συγκεκριμένο ζώο.
    public boolean animalExists(long animalId)
            throws SQLException {

        String sql = """
                SELECT COUNT(*) AS total
                FROM animals
                WHERE animals_id = ?
                """;

        return executeCountQuery(sql, animalId) > 0;
    }

    // Ελέγχει εάν υπάρχει συγκεκριμένο microchip.
    public boolean microchipExists(String microchip)
            throws SQLException {

        validateText(microchip, "Microchip");

        String sql = """
                SELECT COUNT(*) AS total
                FROM animals
                WHERE microchip_number = ?
                """;

        return executeCountQuery(sql, microchip) > 0;
    }

    // =====================================================
    // COUNT METHODS
    // =====================================================

    // Μετρά όλα τα καταγεγραμμένα ζώα.
    public long countAnimals() throws SQLException {

        String sql = """
                SELECT COUNT(*) AS total
                FROM animals
                """;

        return executeCountQuery(sql);
    }

    // Μετρά ζώα συγκεκριμένου είδους.
    public long countAnimalsBySpecies(long speciesId)
            throws SQLException {

        String sql = """
                SELECT COUNT(*) AS total
                FROM animals
                WHERE species_id = ?
                """;

        return executeCountQuery(sql, speciesId);
    }

    // Μετρά ζώα συγκεκριμένης φυλής.
    public long countAnimalsByBreed(long breedId)
            throws SQLException {

        String sql = """
                SELECT COUNT(*) AS total
                FROM animals
                WHERE breed_id = ?
                """;

        return executeCountQuery(sql, breedId);
    }

    // Μετρά ζώα συγκεκριμένου οργανισμού.
    public long countAnimalsByOrganization(
            long organizationId) throws SQLException {

        String sql = """
                SELECT COUNT(*) AS total
                FROM animals
                WHERE organization_id = ?
                """;

        return executeCountQuery(sql, organizationId);
    }

    // Μετρά ζώα βάσει φύλου.
    public long countAnimalsBySex(String sex)
            throws SQLException {

        String sql = """
                SELECT COUNT(*) AS total
                FROM animals
                WHERE sex = ?
                """;

        return executeCountQuery(sql, sex);
    }

    // Μετρά ζώα με microchip.
    public long countAnimalsWithMicrochip()
            throws SQLException {

        String sql = """
                SELECT COUNT(*) AS total
                FROM animals
                WHERE microchip_number IS NOT NULL
                AND TRIM(microchip_number) <> ''
                """;

        return executeCountQuery(sql);
    }

    // Μετρά ζώα χωρίς microchip.
    public long countAnimalsWithoutMicrochip()
            throws SQLException {

        String sql = """
                SELECT COUNT(*) AS total
                FROM animals
                WHERE microchip_number IS NULL
                OR TRIM(microchip_number) = ''
                """;

        return executeCountQuery(sql);
    }

    // Μετρά ζώα με ειδικές ανάγκες.
    public long countAnimalsWithSpecialNeeds()
            throws SQLException {

        String sql = """
                SELECT COUNT(*) AS total
                FROM animals
                WHERE special_needs_summary IS NOT NULL
                AND TRIM(special_needs_summary) <> ''
                """;

        return executeCountQuery(sql);
    }

    // =====================================================
    // INSERT METHODS
    // =====================================================

    // Καταχωρίζει ένα νέο ζώο.
    public long insertAnimal(Animals animal)
            throws SQLException {

        validateAnimal(animal);

        String sql = """
                INSERT INTO animals (
                    name,
                    sex,
                    microchip_number,
                    color,
                    species_id,
                    breed_id,
                    organization_id,
                    special_needs_summary
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(
                             sql,
                             Statement.RETURN_GENERATED_KEYS)) {

            setAnimalParameters(statement, animal);

            int rows = statement.executeUpdate();

            if (rows != 1) {

                throw new SQLException(
                        "Animal insertion failed");
            }

            try (ResultSet keys =
                         statement.getGeneratedKeys()) {

                if (keys.next()) {

                    long id = keys.getLong(1);

                    animal.setAnimalId(id);

                    return id;
                }
            }

            throw new SQLException(
                    "Generated animal ID not found");
        }
    }

    // =====================================================
    // UPDATE METHODS
    // =====================================================

    // Ενημερώνει όλα τα στοιχεία ενός ζώου.
    public boolean updateAnimal(Animals animal)
            throws SQLException {

        validateAnimal(animal);

        validateId(animal.getAnimalId());

        String sql = """
                UPDATE animals
                SET name = ?,
                    sex = ?,
                    microchip_number = ?,
                    color = ?,
                    species_id = ?,
                    breed_id = ?,
                    organization_id = ?,
                    special_needs_summary = ?
                WHERE animals_id = ?
                """;

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            setAnimalParameters(statement, animal);

            statement.setLong(9, animal.getAnimalId());

            return statement.executeUpdate() == 1;
        }
    }

    // Ενημερώνει το όνομα του ζώου.
    public boolean updateAnimalName(
            long animalId, String name)
            throws SQLException {

        validateId(animalId);
        validateText(name, "Name");

        String sql = """
                UPDATE animals
                SET name = ?
                WHERE animals_id = ?
                """;

        return executeUpdate(sql, name, animalId) == 1;
    }

    // Ενημερώνει το φύλο του ζώου.
    public boolean updateAnimalSex(
            long animalId, String sex)
            throws SQLException {

        validateId(animalId);

        String sql = """
                UPDATE animals
                SET sex = ?
                WHERE animals_id = ?
                """;

        return executeUpdate(
                sql,
                sex == null ? "UNKNOWN" : sex,
                animalId) == 1;
    }

    // Ενημερώνει το microchip του ζώου.
    public boolean updateAnimalMicrochip(
            long animalId, String microchip)
            throws SQLException {

        validateId(animalId);

        if (microchip != null) {
            validateText(microchip, "Microchip");
        }

        String sql = """
                UPDATE animals
                SET microchip_number = ?
                WHERE animals_id = ?
                """;

        return executeUpdate(
                sql, microchip, animalId) == 1;
    }

    // Ενημερώνει το χρώμα του ζώου.
    public boolean updateAnimalColor(
            long animalId, String color)
            throws SQLException {

        validateId(animalId);

        String sql = """
                UPDATE animals
                SET color = ?
                WHERE animals_id = ?
                """;

        return executeUpdate(
                sql, color, animalId) == 1;
    }

    // Ενημερώνει το είδος και καθαρίζει την παλιά φυλή.
    public boolean updateAnimalSpecies(
            long animalId, long speciesId)
            throws SQLException {

        validateId(animalId);
        validateId(speciesId);

        String sql = """
                UPDATE animals
                SET species_id = ?,
                    breed_id = NULL
                WHERE animals_id = ?
                """;

        return executeUpdate(
                sql, speciesId, animalId) == 1;
    }

    // Ενημερώνει τη φυλή του ζώου.
    public boolean updateAnimalBreed(
            long animalId, long breedId)
            throws SQLException {

        validateId(animalId);
        validateId(breedId);

        String sql = """
                UPDATE animals
                SET breed_id = ?
                WHERE animals_id = ?
                """;

        return executeUpdate(
                sql, breedId, animalId) == 1;
    }

    // Ενημερώνει ταυτόχρονα είδος και φυλή.
    public boolean updateAnimalSpeciesAndBreed(
            long animalId,
            long speciesId,
            long breedId) throws SQLException {

        validateId(animalId);
        validateId(speciesId);
        validateId(breedId);

        String sql = """
                UPDATE animals
                SET species_id = ?,
                    breed_id = ?
                WHERE animals_id = ?
                """;

        return executeUpdate(
                sql,
                speciesId,
                breedId,
                animalId) == 1;
    }

    // Αφαιρεί τη συσχέτιση με συγκεκριμένη φυλή.
    public boolean removeAnimalBreed(long animalId)
            throws SQLException {

        validateId(animalId);

        String sql = """
                UPDATE animals
                SET breed_id = NULL
                WHERE animals_id = ?
                """;

        return executeUpdate(sql, animalId) == 1;
    }

    // Ενημερώνει τον οργανισμό του ζώου.
    public boolean updateAnimalOrganization(
            long animalId, long organizationId)
            throws SQLException {

        validateId(animalId);
        validateId(organizationId);

        String sql = """
                UPDATE animals
                SET organization_id = ?
                WHERE animals_id = ?
                """;

        return executeUpdate(
                sql, organizationId, animalId) == 1;
    }

    // Αφαιρεί τη συσχέτιση με οργανισμό.
    public boolean removeAnimalOrganization(
            long animalId) throws SQLException {

        validateId(animalId);

        String sql = """
                UPDATE animals
                SET organization_id = NULL
                WHERE animals_id = ?
                """;

        return executeUpdate(sql, animalId) == 1;
    }

    // Αντικαθιστά την περιγραφή των ειδικών αναγκών.
    public boolean updateAnimalSpecialNeeds(
            long animalId, String specialNeeds)
            throws SQLException {

        validateId(animalId);

        String sql = """
                UPDATE animals
                SET special_needs_summary = ?
                WHERE animals_id = ?
                """;

        return executeUpdate(
                sql, specialNeeds, animalId) == 1;
    }

    // Προσθέτει νέες πληροφορίες στις υπάρχουσες.
    public boolean addAnimalSpecialNeeds(
            long animalId, String notes)
            throws SQLException {

        validateId(animalId);
        validateText(notes, "Notes");

        String sql = """
                UPDATE animals
                SET special_needs_summary = CONCAT_WS(
                    CHAR(10),
                    NULLIF(special_needs_summary, ''),
                    ?
                )
                WHERE animals_id = ?
                """;

        return executeUpdate(sql, notes, animalId) == 1;
    }

    // =====================================================
    // DELETE METHODS
    // =====================================================

    // Διαγράφει οριστικά ένα ζώο.
    public boolean deleteAnimal(long animalId)
            throws SQLException {

        validateId(animalId);

        String sql = """
                DELETE FROM animals
                WHERE animals_id = ?
                """;

        return executeUpdate(sql, animalId) == 1;
    }

    // =====================================================
    // QUERY EXECUTION METHODS
    // =====================================================

    private List<Animals> executeQuery(
            String sql, Object... parameters)
            throws SQLException {

        List<Animals> animals = new ArrayList<>();

        try (Connection connection =
                     DatabaseConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            setParameters(statement, parameters);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                while (resultSet.next()) {

                    animals.add(mapAnimal(resultSet));
                }
            }
        }

        return animals;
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

    // Κοινή αντιστοίχιση για INSERT και UPDATE.
    private void setAnimalParameters(
            PreparedStatement statement,
            Animals animal) throws SQLException {

        statement.setString(1, animal.getName());

        statement.setString(
                2,
                animal.getSex() == null
                        ? "UNKNOWN"
                        : animal.getSex());

        statement.setString(
                3, animal.getMicrochipNumber());

        statement.setString(
                4, animal.getColor());

        setNullableId(
                statement, 5, animal.getSpeciesId());

        setNullableId(
                statement, 6, animal.getBreedId());

        setNullableId(
                statement, 7, animal.getOrganizationId());

        statement.setString(
                8, animal.getSpecialNeedsSummary());
    }

    // Μετατρέπει μη καταχωρισμένα IDs σε SQL NULL.
    private void setNullableId(
            PreparedStatement statement,
            int index,
            Long id) throws SQLException {

        if (id == null || id == 0) {

            statement.setNull(index, Types.BIGINT);

        } else if (id < 0) {

            throw new IllegalArgumentException(
                    "Foreign key ID cannot be negative");

        } else {

            statement.setLong(index, id);
        }
    }

    // =====================================================
    // RESULTSET MAPPING
    // =====================================================

    private Animals mapAnimal(ResultSet resultSet)
            throws SQLException {

        Animals animal = new Animals();

        // PRIMARY KEY

        animal.setAnimalId(
                resultSet.getLong("animals_id"));

        // BASIC INFORMATION

        animal.setName(
                resultSet.getString("name"));

        animal.setSex(
                resultSet.getString("sex"));

        animal.setMicrochipNumber(
                resultSet.getString("microchip_number"));

        animal.setColor(
                resultSet.getString("color"));

        // FOREIGN KEYS

        animal.setSpeciesId(
                resultSet.getLong("species_id"));

        animal.setBreedId(
                resultSet.getLong("breed_id"));

        animal.setOrganizationId(
                resultSet.getLong("organization_id"));

        // SPECIAL NEEDS

        animal.setSpecialNeedsSummary(
                resultSet.getString("special_needs_summary"));

        return animal;
    }

    // =====================================================
    // INPUT VALIDATION
    // =====================================================

    private void validateAnimal(Animals animal) {

        if (animal == null) {

            throw new IllegalArgumentException(
                    "Animal cannot be null");
        }

        validateText(animal.getName(), "Animal name");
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

