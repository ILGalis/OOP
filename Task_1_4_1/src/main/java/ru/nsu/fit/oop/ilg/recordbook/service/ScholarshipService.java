package ru.nsu.fit.oop.ilg.recordbook.service;

import java.util.List;

import ru.nsu.fit.oop.ilg.recordbook.core.Grade;
import ru.nsu.fit.oop.ilg.recordbook.core.PassFail;
import ru.nsu.fit.oop.ilg.recordbook.core.RecordBook;
import ru.nsu.fit.oop.ilg.recordbook.core.Semester;

/**
 * Сервис проверки повышенной стипендии.
 */
public class ScholarshipService {

    /**
     * Проверяет возможность получения повышенной стипендии.
     *
     * @param recordBook зачетная книжка
     * @return true, если стипендия положена
     */
    public boolean canGetIncreasedScholarship(RecordBook recordBook) {
        List<Semester> semesters = recordBook.getSemesters();
        if (semesters.isEmpty()) {
            return false;
        }

        Semester currentSemester = semesters.get(semesters.size() - 1);
        for (Grade g : currentSemester.getGrades().values()) {
            if (g == Grade.ENOUGH || g == Grade.BAD) {
                return false;
            }
        }
        for (PassFail p : currentSemester.getPasses().values()) {
            if (p == PassFail.FAIL) {
                return false;
            }
        }
        return true;
    }
}