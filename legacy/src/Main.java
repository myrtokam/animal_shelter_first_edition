import DbEntitiesConnection.*;
import Model.Health.Allergy;
import Model.Health.Animals;
import Model.Health.Appoitment_types;
import Model.Health.MedicalCondition;
import Service.MedicationService;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Main {

    // ==========================================
    // TEST IDS
    // ==========================================

    private static final long ANIMAL_ID = 1;
    private static final long CONDITION_ID = 1;
    private static final long MEDICAL_RECORD_ID = 1;
    private static final long TREATMENT_PLAN_ID = 1;
    private static final long MEDICATION_ID = 1;
    private static final long ADMINISTRATION_ID = 1;
    private static final long APPOINTMENT_ID = 1;
    private static final long APPOINTMENT_TYPE_ID = 1;
    private static final long VETERINARIAN_ID = 1;
    private static final long ORGANIZATION_ID = 1;


    // ==========================================
    // MAIN
    // ==========================================

    static void main(String[] args) throws SQLException {

        testMedicalRecords();

        testMedicalConditions();

        testAllergies();

        testAnimals();

        testTreatments();

        testMedications();

        testMedicationService();

        testAppointments();

        testAppointmentTypes();

        System.out.println("\n===== END OF DATABASE READ =====");
    }


    // ==========================================
    // MEDICAL RECORDS
    // ==========================================

    public static void testMedicalRecords() throws SQLException {

        MedicalRecordsDAO dao = new MedicalRecordsDAO();

        dao.testConnection();

        printSection("ALL MEDICAL RECORDS");
        printResults(dao.getAllMedicalRecords());

        printSection("MEDICAL RECORD BY ID");
        System.out.println(dao.getMedicalRecordById(1));

        printSection("MEDICAL RECORDS BY ANIMAL");
        printResults(dao.getMedicalRecordsByAnimalId(1));

        printSection("MEDICAL RECORDS BY NAME");
        printResults(dao.getMedicalRecordsByName("Medical"));

        printSection("MEDICAL RECORDS BY STATUS");
        printResults(dao.getMedicalRecordsByStatus("ACTIVE"));

        printSection("ACTIVE MEDICAL RECORDS");
        printResults(dao.getActiveMedicalRecords());

        printSection("INACTIVE MEDICAL RECORDS");
        printResults(dao.getInactiveMedicalRecords());

        printSection("PENDING MEDICAL RECORDS");
        printResults(dao.getPendingMedicalRecords());

        printSection("COMPLETED MEDICAL RECORDS");
        printResults(dao.getCompletedMedicalRecords());

        printSection("MEDICAL RECORDS IN REVIEW");
        printResults(dao.getMedicalRecordsInReview());

        printSection("ARCHIVED MEDICAL RECORDS");
        printResults(dao.getArchivedMedicalRecords());

        printSection("ACTIVE MEDICAL RECORDS BY ANIMAL");
        printResults(dao.getActiveMedicalRecordsByAnimal(1));

        printSection("COMPLETED MEDICAL RECORDS BY ANIMAL");
        printResults(dao.getCompletedMedicalRecordsByAnimal(1));

        printSection("MEDICAL RECORDS WITHOUT ANIMAL");
        printResults(dao.getMedicalRecordsWithoutAnimal());

        printSection("MEDICAL RECORDS WITHOUT STATUS");
        printResults(dao.getMedicalRecordsWithoutStatus());

        printSection("MEDICAL RECORDS WITHOUT NAME");
        printResults(dao.getMedicalRecordsWithoutName());

        printSection("PAGINATION");
        printResults(dao.getMedicalRecordsPaginated(10, 0));

        printSection("MEDICAL RECORD EXISTS");
        System.out.println(dao.medicalRecordExists(1));

        printSection("ANIMAL HAS MEDICAL RECORDS");
        System.out.println(dao.animalHasMedicalRecords(1));

        printSection("ANIMAL HAS ACTIVE MEDICAL RECORDS");
        System.out.println(dao.animalHasActiveMedicalRecords(1));

        printSection("TOTAL MEDICAL RECORDS");
        System.out.println(dao.countMedicalRecords());

        printSection("COUNT RECORDS BY ANIMAL");
        System.out.println(dao.countMedicalRecordsByAnimal(1));

        printSection("COUNT ACTIVE RECORDS");
        System.out.println(dao.countActiveMedicalRecords());

        printSection("COUNT COMPLETED RECORDS");
        System.out.println(dao.countCompletedMedicalRecords());

        printSection("COUNT PENDING RECORDS");
        System.out.println(dao.countPendingMedicalRecords());

        printSection("COUNT ARCHIVED RECORDS");
        System.out.println(dao.countArchivedMedicalRecords());

        printSection("COUNT RECORDS WITHOUT ANIMAL");
        System.out.println(dao.countMedicalRecordsWithoutAnimal());

        printSection("COUNT ANIMALS WITH MEDICAL RECORDS");
        System.out.println(dao.countAnimalsWithMedicalRecords());
    }
    // ==========================================
    // ALLERGIES
    // ==========================================


    public static void testAllergies() throws SQLException {

        AllergyDAO allergyDao = new AllergyDAO();

        allergyDao.testConnection();

        // ALL ALLERGIES

        printSection("ALL ALLERGIES");

        printResults(allergyDao.getAllAllergies());

        // ALLERGY BY ID

        printSection("ALLERGY BY ID");

        Allergy foundAllergy =
                allergyDao.getAllergyById(1);

        if (foundAllergy != null) {

            System.out.println(foundAllergy);

        } else {

            System.out.println("Allergy not found");
        }

        // ALLERGIES BY NAME

        printSection("ALLERGIES BY NAME");

        printResults(
                allergyDao.getAllergiesByName("Allergy")
        );

        // ALLERGIES BY DESCRIPTION

        printSection("ALLERGIES BY DESCRIPTION");

        printResults(
                allergyDao.getAllergiesByDescription("DEMO")
        );

        // ALLERGIES BY STATUS

        printSection("ALLERGIES BY STATUS");

        printResults(
                allergyDao.getAllergiesByStatus("ACTIVE")
        );

        // ACTIVE ALLERGIES

        printSection("ACTIVE ALLERGIES");

        printResults(allergyDao.getActiveAllergies());

        // INACTIVE ALLERGIES

        printSection("INACTIVE ALLERGIES");

        printResults(allergyDao.getInactiveAllergies());

        // PENDING ALLERGIES

        printSection("PENDING ALLERGIES");

        printResults(allergyDao.getPendingAllergies());

        // ALLERGIES IN REVIEW

        printSection("ALLERGIES IN REVIEW");

        printResults(allergyDao.getAllergiesInReview());

        // COMPLETED ALLERGIES

        printSection("COMPLETED ALLERGIES");

        printResults(allergyDao.getCompletedAllergies());

        // CHECK IF ALLERGY EXISTS

        printSection("CHECK ALLERGY EXISTS");

        System.out.println(
                allergyDao.allergyExists(1)
        );

        // CHECK ALLERGY NAME

        printSection("CHECK ALLERGY NAME EXISTS");

        System.out.println(
                allergyDao.allergyNameExists(
                        "DEMO - Allergy 01")
        );

        // COUNT ALLERGIES

        printSection("TOTAL ALLERGIES");

        System.out.println(
                allergyDao.countAllAllergies()
        );

        // COUNT ALLERGIES BY STATUS

        printSection("ALLERGIES COUNT BY STATUS");

        System.out.println(
                allergyDao.countAllergiesByStatus("PENDING")
        );

        // COUNT ACTIVE ALLERGIES

        printSection("ACTIVE ALLERGIES COUNT");

        System.out.println(
                allergyDao.countActiveAllergies()
        );

        // COUNT INACTIVE ALLERGIES

        printSection("INACTIVE ALLERGIES COUNT");

        System.out.println(
                allergyDao.countInactiveAllergies()
        );
    }


    // ==========================================
    // ANIMALS
    // ==========================================


    public static void testAnimals() throws SQLException {

        AnimalDAO animalDao = new AnimalDAO();

        animalDao.testConnection();

        // ALL ANIMALS

        printSection("ALL ANIMALS");

        printResults(animalDao.getAnimals());

        // ANIMAL BY ID

        printSection("ANIMAL BY ID");

        Animals found = animalDao.getAnimalById(ANIMAL_ID);

        System.out.println(
                found != null ? found : "Animal not found");

        // ANIMAL BY MICROCHIP

        printSection("ANIMAL BY MICROCHIP");

        if (found != null
                && found.getMicrochipNumber() != null
                && !found.getMicrochipNumber().isBlank()) {

            System.out.println(
                    animalDao.getAnimalByMicrochip(
                            found.getMicrochipNumber())
            );

        } else {

            System.out.println("No microchip available for test");
        }

        // ANIMALS BY NAME

        printSection("ANIMALS BY NAME");

        printResults(
                animalDao.getAnimalsByName("Animal"));

        // ANIMALS BY SEX

        printSection("MALE ANIMALS");

        printResults(
                animalDao.getAnimalsBySex("MALE"));

        printSection("FEMALE ANIMALS");

        printResults(
                animalDao.getAnimalsBySex("FEMALE"));

        printSection("UNKNOWN SEX");

        printResults(
                animalDao.getAnimalsBySex("UNKNOWN"));

        // ANIMALS BY COLOR

        printSection("ANIMALS BY COLOR");

        printResults(
                animalDao.getAnimalsByColor("Black"));

        // ANIMALS BY SPECIES

        printSection("ANIMALS BY SPECIES");

        printResults(
                animalDao.getAnimalsBySpecies(1));

        // ANIMALS BY BREED

        printSection("ANIMALS BY BREED");

        printResults(
                animalDao.getAnimalsByBreed(1));

        // ANIMALS BY ORGANIZATION

        printSection("ANIMALS BY ORGANIZATION");

        printResults(
                animalDao.getAnimalsByOrganization(
                        ORGANIZATION_ID));

        // ANIMALS BY SPECIES AND BREED

        printSection("ANIMALS BY SPECIES AND BREED");

        printResults(
                animalDao.getAnimalsBySpeciesAndBreed(1, 1));

        // ANIMALS WITH MICROCHIP

        printSection("ANIMALS WITH MICROCHIP");

        printResults(
                animalDao.getAnimalsWithMicrochip());

        // ANIMALS WITHOUT MICROCHIP

        printSection("ANIMALS WITHOUT MICROCHIP");

        printResults(
                animalDao.getAnimalsWithoutMicrochip());

        // SPECIAL NEEDS

        printSection("ANIMALS WITH SPECIAL NEEDS");

        printResults(
                animalDao.getAnimalsWithSpecialNeeds());

        printSection("SEARCH SPECIAL NEEDS");

        printResults(
                animalDao.getAnimalsBySpecialNeeds("Care"));

        // MISSING INFORMATION

        printSection("ANIMALS WITHOUT ORGANIZATION");

        printResults(
                animalDao.getAnimalsWithoutOrganization());

        printSection("ANIMALS WITHOUT BREED");

        printResults(
                animalDao.getAnimalsWithoutBreed());

        printSection("ANIMALS WITHOUT SPECIES");

        printResults(
                animalDao.getAnimalsWithoutSpecies());

        // PAGINATION

        printSection("PAGINATION - FIRST 10 ANIMALS");

        printResults(
                animalDao.getAnimalsPaginated(10, 0));

        printSection("PAGINATION - NEXT 10 ANIMALS");

        printResults(
                animalDao.getAnimalsPaginated(10, 10));

        // EXISTENCE CHECK

        printSection("ANIMAL EXISTS");

        System.out.println(
                animalDao.animalExists(ANIMAL_ID));

        printSection("MICROCHIP EXISTS");

        if (found != null
                && found.getMicrochipNumber() != null
                && !found.getMicrochipNumber().isBlank()) {

            System.out.println(
                    animalDao.microchipExists(
                            found.getMicrochipNumber()));
        }

        // COUNT METHODS

        printSection("TOTAL ANIMALS");

        System.out.println(
                animalDao.countAnimals());

        printSection("COUNT BY SPECIES");

        System.out.println(
                animalDao.countAnimalsBySpecies(1));

        printSection("COUNT BY BREED");

        System.out.println(
                animalDao.countAnimalsByBreed(1));

        printSection("COUNT BY ORGANIZATION");

        System.out.println(
                animalDao.countAnimalsByOrganization(
                        ORGANIZATION_ID));

        printSection("COUNT MALE ANIMALS");

        System.out.println(
                animalDao.countAnimalsBySex("MALE"));

        printSection("COUNT FEMALE ANIMALS");

        System.out.println(
                animalDao.countAnimalsBySex("FEMALE"));

        printSection("COUNT WITH MICROCHIP");

        System.out.println(
                animalDao.countAnimalsWithMicrochip());

        printSection("COUNT WITHOUT MICROCHIP");

        System.out.println(
                animalDao.countAnimalsWithoutMicrochip());

        printSection("COUNT WITH SPECIAL NEEDS");

        System.out.println(
                animalDao.countAnimalsWithSpecialNeeds());
    }


    // ==========================================
    // TREATMENTS
    // ==========================================


    public static void testTreatments() throws SQLException {

        TreatmentDAO dao = new TreatmentDAO();

        dao.testConnection();

        // TREATMENT PLANS

        printSection("ALL TREATMENT PLANS");
        printResults(dao.getAllTreatmentPlans());

        printSection("TREATMENT PLAN BY ID");
        System.out.println(dao.getTreatmentPlanById(1));

        printSection("TREATMENT PLANS BY ANIMAL");
        printResults(dao.getTreatmentPlansByAnimal(1));

        printSection("TREATMENT PLANS BY STATUS");
        printResults(dao.getTreatmentPlansByStatus("ACTIVE"));

        printSection("TREATMENT PLANS BY ORGANIZATION");
        printResults(dao.getTreatmentPlansByOrganization(1));

        printSection("TOTAL TREATMENT PLANS");
        System.out.println(dao.countTreatmentPlans());


        // TREATMENT PROGRESS

        printSection("ALL TREATMENT PROGRESS");
        printResults(dao.getAllTreatmentProgress());

        printSection("TREATMENT PROGRESS BY ID");
        System.out.println(dao.getTreatmentProgressById(1));

        printSection("PROGRESS BY TREATMENT PLAN");
        printResults(dao.getTreatmentProgress(1));

        printSection("PROGRESS BY ANIMAL");
        printResults(dao.getTreatmentProgressByAnimal(1));

        printSection("PROGRESS BY STATUS");
        printResults(dao.getTreatmentProgressByStatus("ACTIVE"));

        printSection("PROGRESS BY ORGANIZATION");
        printResults(dao.getTreatmentProgressByOrganization(1));

        printSection("TOTAL PROGRESS RECORDS");
        System.out.println(dao.countTreatmentProgress());


        // PARASITE TREATMENTS

        printSection("ALL PARASITE TREATMENTS");
        printResults(dao.getAllParasiteTreatments());

        printSection("PARASITE TREATMENT BY ID");
        System.out.println(dao.getParasiteTreatmentById(1));

        printSection("PARASITE TREATMENTS BY ANIMAL");
        printResults(dao.getParasiteTreatmentsByAnimal(1));

        printSection("PARASITE TREATMENTS BY STATUS");
        printResults(dao.getParasiteTreatmentsByStatus("ACTIVE"));

        printSection("PARASITE TREATMENTS BY ORGANIZATION");
        printResults(dao.getParasiteTreatmentsByOrganization(1));

        printSection("TOTAL PARASITE TREATMENTS");
        System.out.println(dao.countParasiteTreatments());


        // CLINICAL FOLLOW-UP

        printSection("TREATMENTS REQUIRING FOLLOW-UP");
        printResults(dao.getTreatmentPlansRequiringFollowup());

        printSection("OVERDUE FOLLOW-UPS");
        printResults(dao.getOverdueFollowups());

        printSection("OVERDUE REVIEWS");
        printResults(dao.getOverdueReviews());
    }



    // ==========================================
    // MEDICATIONS
    // ==========================================

    public static void testMedications() throws SQLException {
        MedicationDAO dao = new MedicationDAO();
        dao.testConnection();

        printSection("GET ALL MEDICATIONS");
        printResults(dao.getAllMedications());

        printSection("GET MEDICATION BY ID");
        System.out.println(dao.getMedicationById(MEDICATION_ID));

        printSection("GET ALL MEDICATION SCHEDULES");
        printResults(dao.getAllMedicationSchedules());

        printSection("GET MEDICATION SCHEDULE BY ID");
        System.out.println(dao.getMedicationScheduleById(1));

        printSection("GET MEDICATION SCHEDULES BY ANIMAL");
        printResults(dao.getMedicationSchedulesByAnimal(ANIMAL_ID));

        printSection("GET MEDICATION SCHEDULES BY PRESCRIPTION ITEM");
        printResults(dao.getMedicationSchedulesByPrescriptionItem(1));

        printSection("GET MEDICATION SCHEDULES BY ORGANIZATION");
        printResults(dao.getMedicationSchedulesByOrganization(ORGANIZATION_ID));

        printSection("GET ALL ADMINISTRATIONS");
        printResults(dao.getAllAdministrations());

        printSection("GET ADMINISTRATION BY ID");
        System.out.println(dao.getAdministrationById(ADMINISTRATION_ID));

        printSection("GET ADMINISTRATIONS BY OUTCOME");
        printResults(dao.getAdministrationsByOutcome("GIVEN"));

        printSection("GET ADMINISTRATIONS BY ANIMAL");
        printResults(dao.getAdministrationsByAnimal(ANIMAL_ID));

        printSection("GET ADMINISTRATIONS BY MEDICATION SCHEDULE");
        printResults(dao.getAdministrationsByMedicationSchedule(1));

        printSection("GET ADMINISTRATIONS BY ORGANIZATION");
        printResults(dao.getAdministrationsByOrganization(ORGANIZATION_ID));

        printSection("GET ALL ADMINISTRATION DETAILS");
        printResults(dao.getAllAdministrationDetails());

        printSection("GET ADMINISTRATION DETAILS BY ID");
        System.out.println(dao.getAdministrationDetailsById(1));

        printSection("GET ADMINISTRATION DETAILS");
        printResults(dao.getAdministrationDetails(ADMINISTRATION_ID));

        printSection("GET ALL PRESCRIPTION ITEMS");
        printResults(dao.getAllPrescriptionItems());

        printSection("GET PRESCRIPTION ITEM BY ID");
        System.out.println(dao.getPrescriptionItemById(1));

        printSection("GET PRESCRIPTION ITEMS BY PRESCRIPTION");
        printResults(dao.getPrescriptionItemsByPrescription(1));

        printSection("GET PRESCRIPTION ITEMS BY MEDICATION");
        printResults(dao.getPrescriptionItemsByMedication(MEDICATION_ID));

        printSection("GET PRESCRIPTION ITEMS BY ORGANIZATION");
        printResults(dao.getPrescriptionItemsByOrganization(ORGANIZATION_ID));

        printSection("GET ALL DOSAGE UNITS");
        printResults(dao.getAllDosageUnits());

        printSection("GET DOSAGE UNIT BY ID");
        System.out.println(dao.getDosageUnitById(1));

        printSection("GET DOSAGE UNITS BY CODE");
        printResults(dao.getDosageUnitsByCode("mg"));

        printSection("GET DOSAGE UNITS BY DIMENSION");
        printResults(dao.getDosageUnitsByDimension("MASS"));

        printSection("GET ALL ADMINISTRATION ROUTES");
        printResults(dao.getAllAdministrationRoutes());

        printSection("GET ADMINISTRATION ROUTE BY ID");
        System.out.println(dao.getAdministrationRouteById(1));

        printSection("GET ADMINISTRATION ROUTES BY CODE");
        printResults(dao.getAdministrationRoutesByCode("ORAL"));

        printSection("HAS ADMINISTRATION RECORD");
        System.out.println(dao.hasAdministrationRecord(ADMINISTRATION_ID));
    }


    // ==========================================
    // APPOINTMENTS
    // ==========================================

    public static void testAppointments() throws SQLException {

        AppointmentDAO dao = new AppointmentDAO();

        dao.testConnection();

        printSection("ALL APPOINTMENTS");
        printResults(dao.getAllAppointments());

        printSection("APPOINTMENT BY ID");
        System.out.println(dao.getAppointmentById(1));

        printSection("APPOINTMENTS BY ANIMAL");
        printResults(dao.getAppointmentsByAnimal(1));

        printSection("APPOINTMENTS BY VETERINARIAN");
        printResults(dao.getAppointmentsByVeterinarian(1));

        printSection("APPOINTMENTS BY ORGANIZATION");
        printResults(dao.getAppointmentsByOrganization(1));

        printSection("APPOINTMENT TYPES");
        printResults(dao.getAppointmentTypes());

        printSection("ACTIVE APPOINTMENT TYPES");
        printResults(dao.getActiveAppointmentTypes());

        printSection("GENERAL CONSULTATIONS");
        printResults(dao.getGeneralConsultations());

        printSection("SCHEDULED APPOINTMENTS");
        printResults(dao.getScheduledAppointments());

        printSection("WALK-IN APPOINTMENTS");
        printResults(dao.getWalkInAppointments());

        printSection("UNSCHEDULED APPOINTMENTS");
        printResults(dao.getUnscheduledAppointments());

        printSection("URGENT APPOINTMENTS");
        printResults(dao.getUrgentAppointments());

        printSection("EMERGENCY APPOINTMENTS");
        printResults(dao.getEmergencyAppointments());

        printSection("CRITICAL APPOINTMENTS");
        printResults(dao.getCriticalAppointments());

        printSection("SURGERIES");
        printResults(dao.getSurgeries());

        printSection("EMERGENCY SURGERIES");
        printResults(dao.getEmergencySurgeries());

        printSection("SCHEDULED SURGERIES");
        printResults(dao.getScheduledSurgeries());

        printSection("HOSPITALIZATIONS");
        printResults(dao.getHospitalizations());

        printSection("FOLLOW-UP APPOINTMENTS");
        printResults(dao.getFollowUpAppointments());

        printSection("VACCINATIONS");
        printResults(dao.getVaccinationAppointments());

        printSection("STERILIZATIONS");
        printResults(dao.getSterilizationAppointments());

        printSection("DIAGNOSTIC EXAMINATIONS");
        printResults(dao.getDiagnosticExaminations());

        printSection("COMPLETED APPOINTMENTS");
        printResults(dao.getCompletedAppointments());

        printSection("CANCELLED APPOINTMENTS");
        printResults(dao.getCancelledAppointments());

        printSection("UNCLASSIFIED APPOINTMENTS");
        printResults(dao.getUnclassifiedAppointments());

        printSection("PAGINATION");
        printResults(dao.getAppointmentsPaginated(10, 0));

        printSection("APPOINTMENT EXISTS");
        System.out.println(dao.appointmentExists(1));

        printSection("TOTAL APPOINTMENTS");
        System.out.println(dao.countAppointments());

        printSection("TOTAL APPOINTMENT TYPES");
        System.out.println(dao.countAppointmentTypes());

        printSection("COUNT BY ANIMAL");
        System.out.println(dao.countAppointmentsByAnimal(1));

        printSection("COUNT BY VETERINARIAN");
        System.out.println(
                dao.countAppointmentsByVeterinarian(1));

        printSection("COUNT BY ORGANIZATION");
        System.out.println(
                dao.countAppointmentsByOrganization(1));

        printSection("COUNT COMPLETED APPOINTMENTS");
        System.out.println(
                dao.countAppointmentsByStatus("COMPLETED"));
    }


    // ==========================================
    // APPOINTMENT TYPES
    // ==========================================

    public static void testAppointmentTypes() throws SQLException {

        AppointmentDAO appointmentDao = new AppointmentDAO();


        // ALL APPOINTMENT TYPES

        printSection("ALL APPOINTMENT TYPES");

        List<Appoitment_types> types =
                appointmentDao.getAppointmentTypes();

        printResults(types);


        // ACTIVE APPOINTMENT TYPES

        printSection("ACTIVE APPOINTMENT TYPES");

        printResults(
                appointmentDao.getActiveAppointmentTypes()
        );


        // APPOINTMENT TYPE BY ID

        printSection("APPOINTMENT TYPE BY ID");

        Appoitment_types foundType =
                appointmentDao.getAppointmentTypeById(
                        APPOINTMENT_TYPE_ID
                );

        if (foundType != null) {

            System.out.println(foundType);

        } else {

            System.out.println("Appointment type not found");
        }


        // COUNT APPOINTMENT TYPES

        printSection("APPOINTMENT TYPE COUNT");

        System.out.println(
                "Total appointment types: " +
                        appointmentDao.countAppointmentTypes()
        );
    }


    // ==========================================
    // MEDICAL CONDITIONS
    // ==========================================

    public static void testMedicalConditions() throws SQLException {
        MedicalConditionDAO dao = new MedicalConditionDAO();
        dao.testConnection();

        printSection("ALL MEDICAL CONDITIONS");
        printResults(dao.getAllMedicalConditions());

        printSection("CONDITION BY ID");
        MedicalCondition condition = dao.getConditionById(CONDITION_ID);
        System.out.println(condition != null ? condition : "Condition not found");

        printSection("CONDITIONS BY ANIMAL");
        printResults(dao.getConditionsByAnimal(ANIMAL_ID));

        printSection("ACTIVE CONDITIONS");
        printResults(dao.getActiveConditionsByAnimal(4));

        printSection("CHRONIC CONDITIONS");
        printResults(dao.getChronicConditionsByAnimal(ANIMAL_ID));

        printSection("RESOLVED CONDITIONS");
        printResults(dao.getResolvedConditionsByAnimal(ANIMAL_ID));

        printSection("DIAGNOSIS DATE");
        printResults(dao.getConditionsByDiagnosisDate(LocalDate.now()));

        printSection("CONDITIONS BY STATUS");
        printResults(dao.getConditionsByStatus("ACTIVE"));

        printSection("CONDITIONS BY NAME");
        printResults(dao.getConditionsByName("Medical Condition"));

        printSection("CONDITIONS BY VETERINARIAN");
        printResults(dao.getConditionsByVeterinarian(VETERINARIAN_ID));

        printSection("CONDITIONS BY ORGANIZATION");
        printResults(dao.getConditionsByOrganization(ORGANIZATION_ID));

        printSection("CONDITIONS BY MEDICAL RECORD");
        printResults(dao.getConditionsByMedicalRecord(MEDICAL_RECORD_ID));

        printSection("CLINICAL PRIORITY");
        printResults(dao.getConditionsByClinicalPriority("URGENT"));

        printSection("DIAGNOSIS STATUS");
        printResults(dao.getConditionsByDiagnosisStatus("CONFIRMED"));

        printSection("FOLLOW-UP REQUIRED");
        printResults(dao.getConditionsRequiringFollowup());

        printSection("OVERDUE FOLLOW-UPS");
        printResults(dao.getOverdueFollowups());

        printSection("EMERGENCY CONDITIONS");
        printResults(dao.getEmergencyConditions());

        printSection("UNSIGNED CONDITIONS");
        printResults(dao.getUnsignedConditions());

        printSection("CONDITIONS COUNT BY ANIMAL");
        System.out.println(dao.countConditionsByAnimal(ANIMAL_ID));

        printSection("ANIMALS WITH CONDITION");
        System.out.println(dao.countAnimalsWithCondition("DEMO - Medical Condition 01"));

        printSection("TOTAL MEDICAL CONDITIONS");
        System.out.println(dao.countAllConditions());

    }


    // ==========================================
    // HELPER METHODS
    // ==========================================

    private static void printSection(String title) {

        System.out.println("\n==========================================");

        System.out.println(title);

        System.out.println("==========================================");
    }


    private static void printResults(List<?> results) {

        if (results.isEmpty()) {

            System.out.println("No records found");

            return;
        }

        for (Object result : results) {

            System.out.println(result);
        }

        System.out.println(
                "\nRecords retrieved: " + results.size()
        );
    }


    public static void testMedicationService() {

        MedicationService service = new MedicationService();

        LocalDateTime scheduledAt =
                LocalDateTime.of(2026, 11, 29, 9, 0);

        LocalDateTime administeredAt =
                LocalDateTime.of(2026, 11, 29, 9, 25);

        BigDecimal scheduledDose =
                new BigDecimal("5.0000");

        BigDecimal actualDose =
                new BigDecimal("4.5000");


        printSection("MEDICATION SERVICE TEST");


        System.out.println(
                "Administration delay: "
                        + service.calculateAdministrationDelay(
                        scheduledAt,
                        administeredAt
                ).toMinutes()
                        + " minutes"
        );


        System.out.println(
                "Dose deviation: "
                        + service.calculateDoseDeviation(
                        scheduledDose,
                        actualDose,
                        "mg",
                        "mg"
                )
        );


        System.out.println(
                "Is delayed: "
                        + service.isAdministrationDelayed(
                        scheduledAt,
                        administeredAt
                )
        );


        System.out.println(
                "Has dose deviation: "
                        + service.hasDoseDeviation(
                        scheduledDose,
                        actualDose,
                        "mg",
                        "mg"
                )
        );


        System.out.println(
                "Has administration ID: "
                        + service.hasAdministrationRecord(1L)
        );
    }

}
