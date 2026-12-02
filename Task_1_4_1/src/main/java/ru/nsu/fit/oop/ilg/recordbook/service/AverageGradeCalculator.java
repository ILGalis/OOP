package ru.nsu.fit.oop.ilg.recordbook.service;

import ru.nsu.fit.oop.ilg.recordbook.core.Grade;
import ru.nsu.fit.oop.ilg.recordbook.core.RecordBook;
import ru.nsu.fit.oop.ilg.recordbook.core.Semester;

/**
 * Сервис для расчета среднего балла.
 */
public class AverageGradeCalculator {

    /**
     * Вычисляет средний балл.
     *
     * @param recordBook зачетная книжка
     * @return средний балл
     */
    public double calculate(RecordBook recordBook) {
        double sum = 0;
        int count = 0;
        for (Semester s : recordBook.getSemesters()) {
            for (Grade g : s.getGrades().values()) {
                sum += g.getValue();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }
}