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
import ru.nsu.fit.oop.ilg.recordbook.service.BudgetTransferService;

/**
 * Тесты для BudgetTransferService.
 */
class BudgetTransferServiceTest {
    private BudgetTransferService service;
    private Subject math;
    private Subject history;

    @BeforeEach
    void setUp() {
        service = new BudgetTransferService();
        math = new Subject("Математика", true);
        history = new Subject("История", false);
    }

    @Test
    void shouldNotTransferIfOnBudget() {
        RecordBook budgetBook = new RecordBook(false);
        assertFalse(service.canTransfer(budgetBook));
    }

    @Test
    void shouldTransferIfEmpty() {
        RecordBook paidBook = new RecordBook(true);
        assertTrue(service.canTransfer(paidBook));
    }

    @Test
    void shouldTransferIfNoSatisfactoryInLastTwo() {
        RecordBook paidBook = new RecordBook(true);
        Semester s1 = new Semester(1);
        s1.addGrade(math, Grade.GOOD);

        Semester s2 = new Semester(2);
        s2.addGrade(math, Grade.EXCELLENT);

        Semester s3 = new Semester(3);
        s3.addGrade(history, Grade.ENOUGH);

        paidBook.addSemester(s1);
        paidBook.addSemester(s2);
        paidBook.addSemester(s3);

        assertTrue(service.canTransfer(paidBook));
    }

    @Test
    void shouldNotTransferIfSatisfactoryInLastSession() {
        RecordBook paidBook = new RecordBook(true);
        Semester s1 = new Semester(1);
        s1.addGrade(math, Grade.GOOD);

        Semester s2 = new Semester(2);
        s2.addGrade(math, Grade.ENOUGH);

        paidBook.addSemester(s1);
        paidBook.addSemester(s2);

        assertFalse(service.canTransfer(paidBook));
    }

    @Test
    void shouldNotTransferIfHasFailPassInLastTwo() {
        RecordBook paidBook = new RecordBook(true);
        Semester s1 = new Semester(1);
        s1.addGrade(math, Grade.EXCELLENT);

        Semester s2 = new Semester(2);
        s2.addPass(new Subject("Физкультура", false), PassFail.FAIL);

        paidBook.addSemester(s1);
        paidBook.addSemester(s2);

        assertFalse(service.canTransfer(paidBook));
    }
}