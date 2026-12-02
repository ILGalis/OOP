package ru.nsu.fit.oop.ilg.recordbook;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.nsu.fit.oop.ilg.recordbook.core.Grade;
import ru.nsu.fit.oop.ilg.recordbook.core.PassFail;
import ru.nsu.fit.oop.ilg.recordbook.core.RecordBook;
import ru.nsu.fit.oop.ilg.recordbook.core.Semester;
import ru.nsu.fit.oop.ilg.recordbook.core.Subject;
import ru.nsu.fit.oop.ilg.recordbook.service.ScholarshipService;

/**
 * Тесты для ScholarshipService.
 */
class ScholarshipServiceTest {
    private ScholarshipService service;
    private RecordBook recordBook;

    @BeforeEach
    void setUp() {
        service = new ScholarshipService();
        recordBook = new RecordBook(false);
    }

    @Test
    void shouldNotGetIfEmpty() {
        assertFalse(service.canGetIncreasedScholarship(recordBook));
    }

    @Test
    void shouldGetIfOnlyGoodAndExcellent() {
        Semester s = new Semester(1);
        s.addGrade(new Subject("Math", true), Grade.EXCELLENT);
        s.addGrade(new Subject("Phys", true), Grade.GOOD);
        s.addPass(new Subject("PE", false), PassFail.PASS);
        recordBook.addSemester(s);
        assertTrue(service.canGetIncreasedScholarship(recordBook));
    }

    @Test
    void shouldNotGetIfHasEnough() {
        Semester s = new Semester(1);
        s.addGrade(new Subject("Math", true), Grade.ENOUGH);
        recordBook.addSemester(s);
        assertFalse(service.canGetIncreasedScholarship(recordBook));
    }

    @Test
    void shouldNotGetIfHasFailPass() {
        Semester s = new Semester(1);
        s.addPass(new Subject("PE", false), PassFail.FAIL);
        recordBook.addSemester(s);
        assertFalse(service.canGetIncreasedScholarship(recordBook));
    }
}