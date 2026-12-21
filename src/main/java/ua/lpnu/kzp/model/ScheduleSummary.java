package ua.lpnu.kzp.model;

/**
 * Record representing summary statistics for a schedule.
 *
 * @param validCount       the number of valid records
 * @param totalDurationMin total duration in minutes
 * @param minRoom          the minimum room number
 * @param maxDurationMin   the maximum duration in minutes
 */
public record ScheduleSummary(
        int validCount,
        long totalDurationMin,
        int minRoom,
        int maxDurationMin
) {
}
