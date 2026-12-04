import DbEntitiesConnection.MedicationDAO;
import Service.MedicationService;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;

public class MedicationTest {
    private static void check(boolean value) {
        if (!value) throw new AssertionError("Test failed");
    }

    static void main(String[] args) throws Exception {
        MedicationService s = new MedicationService();
        LocalDateTime t = LocalDateTime.of(2026, 1, 1, 10, 0);
        BigDecimal planned = new BigDecimal("10"), actual = new BigDecimal("8");
        check(s.calculateAdministrationDelay(t, t.plusMinutes(15)).equals(Duration.ofMinutes(15)));
        check(s.isAdministrationDelayed(t, t.plusMinutes(15)));
        check(s.isAdministrationEarly(t, t.minusMinutes(1)));
        check(s.isAdministrationOnTime(t, t));
        check(s.calculateDoseDeviation(planned, actual, "mg", "mg").compareTo(new BigDecimal("-2")) == 0);
        check(s.hasDoseDeviation(planned, actual, "mg", "mg"));
        check(s.calculateDoseDeviationPercentage(planned, actual, "mg", "mg").compareTo(new BigDecimal("-20")) == 0);
        check(!s.canCompareDoses(planned, actual, "mg", "mg", "SKIPPED"));
        check(!s.canCompareDoses(planned, actual, "mg", "mL", "GIVEN"));
        check(s.canCompareDoses(planned, actual, "mg", "mg", "GIVEN"));
        check(!s.hasAdministrationRecord(null));
        check(s.isScheduleOverdue(t, null, t.plusMinutes(1)));
        check(s.wasMedicationRefused("REFUSED"));
        check(s.wasMedicationSkipped("SKIPPED"));
        check(s.hasMatchingAnimal(1L, 1L));
        check(!s.hasMatchingOrganization(1L, 2L));
        check(s.hasAdverseEvents("test"));
        check(!s.hasMissedReason(" "));
        check(s.isPrescriptionActive(t.toLocalDate(), null, t.toLocalDate()));
        System.out.println("19 service checks passed");
        if (args.length > 0 && args[0].equals("db")) {
            MedicationDAO dao = new MedicationDAO();
            dao.testConnection();
            System.out.println("Medications: " + dao.getAllMedications().size());
            System.out.println("Schedules: " + dao.getAllMedicationSchedules().size());
            System.out.println("Administrations: " + dao.getAllAdministrations().size());
            System.out.println("Details: " + dao.getAllAdministrationDetails().size());
            System.out.println("Prescription items: " + dao.getAllPrescriptionItems().size());
            System.out.println("Dosage units: " + dao.getAllDosageUnits().size());
            System.out.println("Routes: " + dao.getAllAdministrationRoutes().size());
        }
    }
}
