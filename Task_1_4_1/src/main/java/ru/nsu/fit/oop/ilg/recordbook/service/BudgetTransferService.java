package ru.nsu.fit.oop.ilg.recordbook.service;

import java.util.List;
import java.util.Map;

import ru.nsu.fit.oop.ilg.recordbook.core.Grade;
import ru.nsu.fit.oop.ilg.recordbook.core.PassFail;
import ru.nsu.fit.oop.ilg.recordbook.core.RecordBook;
import ru.nsu.fit.oop.ilg.recordbook.core.Semester;
import ru.nsu.fit.oop.ilg.recordbook.core.Subject;

/**
 * Сервис проверки возможности перевода на бюджет.
 */
public class BudgetTransferService {

    /**
     * Проверяет возможность перевода на бюджет.
     *
     * @param recordBook зачетная книжка
     * @return true, если перевод возможен
     */
    public boolean canTransfer(RecordBook recordBook) {
        if (!recordBook.isPaidEducation()) {
            return false;
        }
        List<Semester> semesters = recordBook.getSemesters();
        int size = semesters.size();
        if (size == 0) {
            return true;
        }

        List<Semester> lastTwo = semesters.subList(Math.max(0, size - 2), size);

        for (Semester s : lastTwo) {
            for (Map.Entry<Subject, Grade> entry : s.getGrades().entrySet()) {
                if (entry.getKey().isExam() && entry.getValue() == Grade.ENOUGH) {
                    return false;
                }
            }
            for (PassFail p : s.getPasses().values()) {
                if (p == PassFail.FAIL) {
                    return false;
                }
            }
        }
        return true;
    }
}