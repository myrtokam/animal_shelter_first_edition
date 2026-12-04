package Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class MedicationService {
    public Duration calculateAdministrationDelay(LocalDateTime scheduledAt, LocalDateTime administeredAt) {
        if (scheduledAt == null || administeredAt == null)
            throw new IllegalArgumentException("Both dates are required");
        return Duration.between(scheduledAt, administeredAt);
    }

    public BigDecimal calculateDoseDeviation(BigDecimal scheduledDose, BigDecimal actualDose, String scheduledUnit, String actualUnit) {
        if (scheduledDose == null || actualDose == null || scheduledDose.signum() < 0 || actualDose.signum() < 0)
            throw new IllegalArgumentException("Nonnegative doses required");
        if (!hasMatchingDoseUnits(scheduledUnit, actualUnit))
            throw new IllegalArgumentException("Dose units must match");
        return actualDose.subtract(scheduledDose);
    }

    public boolean isAdministrationDelayed(LocalDateTime s, LocalDateTime a) {
        return calculateAdministrationDelay(s, a).compareTo(Duration.ZERO) > 0;
    }

    public boolean hasDoseDeviation(BigDecimal s, BigDecimal a, String su, String au) {
        return calculateDoseDeviation(s, a, su, au).signum() != 0;
    }

    // Checks a loaded record identifier, not database existence.
    public boolean hasAdministrationRecord(Long id) {
        return id != null && id > 0;
    }

    public boolean wasMedicationGiven(String outcome) {
        return "GIVEN".equalsIgnoreCase(outcome);
    }

    public boolean wasMedicationSkipped(String outcome) {
        return "SKIPPED".equalsIgnoreCase(outcome);
    }

    public boolean wasMedicationRefused(String outcome) {
        return "REFUSED".equalsIgnoreCase(outcome);
    }

    public boolean isAdministrationEarly(LocalDateTime s, LocalDateTime a) {
        return calculateAdministrationDelay(s, a).isNegative();
    }

    public boolean isAdministrationOnTime(LocalDateTime s, LocalDateTime a) {
        return calculateAdministrationDelay(s, a).isZero();
    }

    public boolean hasMatchingDoseUnits(String s, String a) {
        return s != null && a != null && !s.isBlank() && !a.isBlank() && s.trim().equals(a.trim());
    }

    public boolean canCompareDoses(BigDecimal s, BigDecimal a, String su, String au, String outcome) {
        return wasMedicationGiven(outcome) && s != null && a != null && s.signum() >= 0 && a.signum() >= 0 && hasMatchingDoseUnits(su, au);
    }

    public BigDecimal calculateDoseDeviationPercentage(BigDecimal s, BigDecimal a, String su, String au) {
        BigDecimal deviation = calculateDoseDeviation(s, a, su, au);
        if (s.signum() == 0) throw new IllegalArgumentException("Scheduled dose cannot be zero");
        return deviation.multiply(BigDecimal.valueOf(100)).divide(s, 2, RoundingMode.HALF_UP);
    }

    public boolean hasAdverseEvents(String notes) {
        return notes != null && !notes.isBlank();
    }

    public boolean hasMissedReason(String reason) {
        return reason != null && !reason.isBlank();
    }

    public boolean hasMatchingAnimal(Long s, Long a) {
        return s != null && s > 0 && s.equals(a);
    }

    public boolean hasMatchingOrganization(Long s, Long a) {
        return s != null && s > 0 && s.equals(a);
    }

    public boolean hasValidPrescriptionDates(LocalDate s, LocalDate e) {
        return s != null && (e == null || !e.isBefore(s));
    }

    public boolean isPrescriptionActive(LocalDate s, LocalDate e, LocalDate date) {
        return date != null && hasValidPrescriptionDates(s, e) && !date.isBefore(s) && (e == null || !date.isAfter(e));
    }

    public boolean isScheduleOverdue(LocalDateTime s, Long id, LocalDateTime now) {
        if (s == null || now == null) throw new IllegalArgumentException("Both dates are required");
        return !hasAdministrationRecord(id) && s.isBefore(now);
    }
}