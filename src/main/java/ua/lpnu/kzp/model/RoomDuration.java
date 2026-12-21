package ua.lpnu.kzp.model;

/**
 * Record representing a combination of a room number and a duration.
 *
 * @param room         the room number (must be positive)
 * @param durationMin the duration in minutes (must be positive)
 */
public record RoomDuration(int room, int durationMin) {
    /**
     * Compact constructor for RoomDuration with validation.
     *
     * @param room         the room number
     * @param durationMin the duration in minutes
     * @throws IllegalArgumentException if invariants are violated
     */
    public RoomDuration {
        if (room <= 0) {
            throw new IllegalArgumentException("Room must be positive: " + room);
        }
        if (durationMin <= 0) {
            throw new IllegalArgumentException("Duration must be positive: " + durationMin);
        }
    }
}
