package ua.lpnu.kzp.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LessonTest {

    @Test
    void testValidLesson() {
        Lesson lesson = new Lesson("Monday", "Math", 101, 90, 30);
        assertEquals("Monday", lesson.dayOfWeek());
        assertEquals("Math", lesson.subject());
        assertEquals(101, lesson.room());
        assertEquals(90, lesson.durationMin());
        assertEquals(30, lesson.studentsCount());
    }

    @Test
    void testInvalidSubject() {
        assertThrows(IllegalArgumentException.class, () -> new Lesson("Monday", "", 101, 90, 30));
        assertThrows(IllegalArgumentException.class, () -> new Lesson("Monday", null, 101, 90, 30));
    }

    @Test
    void testInvalidDay() {
        assertThrows(IllegalArgumentException.class, () -> new Lesson("", "Math", 101, 90, 30));
        assertThrows(IllegalArgumentException.class, () -> new Lesson(null, "Math", 101, 90, 30));
    }

    @Test
    void testInvalidRoom() {
        assertThrows(IllegalArgumentException.class, () -> new Lesson("Monday", "Math", 0, 90, 30));
        assertThrows(IllegalArgumentException.class, () -> new Lesson("Monday", "Math", -1, 90, 30));
    }

    @Test
    void testInvalidDuration() {
        assertThrows(IllegalArgumentException.class, () -> new Lesson("Monday", "Math", 101, 0, 30));
        assertThrows(IllegalArgumentException.class, () -> new Lesson("Monday", "Math", 101, -1, 30));
    }

    @Test
    void testInvalidStudents() {
        assertThrows(IllegalArgumentException.class, () -> new Lesson("Monday", "Math", 101, 90, -1));
    }

    @Test
    void testFromCsvValid() {
        Lesson lesson = Lesson.fromCsv("Monday;Math;101;90;30");
        assertEquals("Monday", lesson.dayOfWeek());
        assertEquals("Math", lesson.subject());
        assertEquals(101, lesson.room());
        assertEquals(90, lesson.durationMin());
        assertEquals(30, lesson.studentsCount());
    }

    @Test
    void testFromCsvInvalidFields() {
        assertThrows(IllegalArgumentException.class, () -> Lesson.fromCsv("Math;Monday;101"));
    }

    @Test
    void testFromCsvInvalidNumberFormat() {
        assertThrows(IllegalArgumentException.class, () -> Lesson.fromCsv("Monday;Math;abc;90;30"));
    }

    @Test
    void testToString() {
        Lesson lesson = new Lesson("Monday", "Math", 101, 90, 30);
        String s = lesson.toString();
        assertTrue(s.contains("Math"));
        assertTrue(s.contains("Monday"));
        assertTrue(s.contains("101"));
    }
}
