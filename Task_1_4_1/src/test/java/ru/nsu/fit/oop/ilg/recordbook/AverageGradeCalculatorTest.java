package ru.nsu.fit.oop.ilg.recordbook;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.nsu.fit.oop.ilg.recordbook.core.Grade;
import ru.nsu.fit.oop.ilg.recordbook.core.RecordBook;
import ru.nsu.fit.oop.ilg.recordbook.core.Semester;
import ru.nsu.fit.oop.ilg.recordbook.core.Subject;
import ru.nsu.fit.oop.ilg.recordbook.service.AverageGradeCalculator;

/**
 * Тесты для AverageGradeCalculator.
 */
class AverageGradeCalculatorTest {
    private AverageGradeCalculator calculator;
    private RecordBook recordBook;
    private Subject math;
    private Subject physics;

    @BeforeEach
    void setUp() {
        calculator = new AverageGradeCalculator();
        recordBook = new RecordBook(false);
        math = new Subject("Математика", true);
        physics = new Subject("Физика", true);
    }

    @Test
    void shouldReturnZeroIfEmpty() {
        assertEquals(0.0, calculator.calculate(recordBook));
    }

    @Test
    void shouldCalculateCorrectly() {
        Semester s1 = new Semester(1);
        s1.addGrade(math, Grade.EXCELLENT);
        s1.addGrade(physics, Grade.GOOD);

        Semester s2 = new Semester(2);
        s2.addGrade(math, Grade.ENOUGH);

        recordBook.addSemester(s1);
        recordBook.addSemester(s2);

        assertEquals(4.0, calculator.calculate(recordBook), 0.01);
    }
}