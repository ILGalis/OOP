package ru.nsu.fit.oop.ilg.recordbook;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.nsu.fit.oop.ilg.recordbook.core.Grade;
import ru.nsu.fit.oop.ilg.recordbook.core.RecordBook;
import ru.nsu.fit.oop.ilg.recordbook.core.Semester;

/**
 * Тесты для класса RecordBook.
 */
class RecordBookTest {
    private RecordBook recordBook;

    @BeforeEach
    void setUp() {
        recordBook = new RecordBook(true);
    }

    @Test
    void shouldBePaidEducation() {
        assertTrue(recordBook.isPaidEducation());
    }

    @Test
    void shouldAddAndGetSemester() {
        Semester s1 = new Semester(1);
        recordBook.addSemester(s1);
        assertEquals(s1, recordBook.getSemester(1));
        assertEquals(1, recordBook.getSemesters().size());
    }

    @Test
    void shouldReturnNullForMissingSemester() {
        assertNull(recordBook.getSemester(99));
    }

    @Test
    void shouldSetAndGetDiplomaWorkGrade() {
        recordBook.setDiplomWorkGrade(Grade.EXCELLENT);
        assertEquals(Grade.EXCELLENT, recordBook.getDiplomWorkGrade());
    }
}