package ua.lpnu.kzp.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RecordsTest {

    @Test
    void testRoomDurationValid() {
        RoomDuration rd = new RoomDuration(101, 90);
        assertEquals(101, rd.room());
        assertEquals(90, rd.durationMin());
    }

    @Test
    void testRoomDurationInvalid() {
        assertThrows(IllegalArgumentException.class, () -> new RoomDuration(0, 90));
        assertThrows(IllegalArgumentException.class, () -> new RoomDuration(101, 0));
    }

    @Test
    void testScheduleSummary() {
        ScheduleSummary summary = new ScheduleSummary(1, 90, 101, 90);
        assertEquals(1, summary.validCount());
        assertEquals(90, summary.totalDurationMin());
        assertEquals(101, summary.minRoom());
        assertEquals(90, summary.maxDurationMin());
    }
}
