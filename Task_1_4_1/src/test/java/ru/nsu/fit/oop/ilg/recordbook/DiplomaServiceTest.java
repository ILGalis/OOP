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
import ru.nsu.fit.oop.ilg.recordbook.service.DiplomaService;

/**
 * Тесты для DiplomaService.
 */
class DiplomaServiceTest {
    private DiplomaService service;
    private RecordBook recordBook;

    @BeforeEach
    void setUp() {
        service = new DiplomaService();
        recordBook = new RecordBook(false);
    }

    @Test
    void shouldNotGetIfHasSatisfactoryGrade() {
        Semester s = new Semester(1);
        s.addGrade(new Subject("Math", true), Grade.ENOUGH);
        recordBook.addSemester(s);
        assertFalse(service.canGetRedDiploma(recordBook));
    }

    @Test
    void shouldNotGetIfHasFailPass() {
        Semester s = new Semester(1);
        s.addGrade(new Subject("Math", true), Grade.EXCELLENT);
        s.addPass(new Subject("PE", false), PassFail.FAIL);
        recordBook.addSemester(s);
        assertFalse(service.canGetRedDiploma(recordBook));
    }

    @Test
    void shouldNotGetIfLessThan75Percent() {
        Semester s = new Semester(1);
        s.addGrade(new Subject("M", true), Grade.EXCELLENT);
        s.addGrade(new Subject("P", true), Grade.GOOD);
        s.addGrade(new Subject("H", true), Grade.GOOD);
        recordBook.addSemester(s);
        assertFalse(service.canGetRedDiploma(recordBook));
    }

    @Test
    void shouldGetIf75PercentAndExcellentWork() {
        Semester s = new Semester(1);
        s.addGrade(new Subject("M", true), Grade.EXCELLENT);
        s.addGrade(new Subject("P", true), Grade.EXCELLENT);
        s.addGrade(new Subject("H", true), Grade.EXCELLENT);
        s.addGrade(new Subject("B", true), Grade.GOOD);
        recordBook.addSemester(s);
        recordBook.setDiplomWorkGrade(Grade.EXCELLENT);

        assertTrue(service.canGetRedDiploma(recordBook));
    }

    @Test
    void shouldPredictIfWorkNotSet() {
        Semester s = new Semester(1);
        s.addGrade(new Subject("M", true), Grade.EXCELLENT);
        recordBook.addSemester(s);
        assertTrue(service.canGetRedDiploma(recordBook));
    }

    @Test
    void shouldNotGetIfWorkNotExcellent() {
        Semester s = new Semester(1);
        s.addGrade(new Subject("M", true), Grade.EXCELLENT);
        recordBook.addSemester(s);
        recordBook.setDiplomWorkGrade(Grade.GOOD);
        assertFalse(service.canGetRedDiploma(recordBook));
    }
}