package ru.nsu.fit.oop.ilg.recordbook.service;

import ru.nsu.fit.oop.ilg.recordbook.core.Grade;
import ru.nsu.fit.oop.ilg.recordbook.core.PassFail;
import ru.nsu.fit.oop.ilg.recordbook.core.RecordBook;
import ru.nsu.fit.oop.ilg.recordbook.core.Semester;

/**
 * Сервис проверки возможности получения красного диплома.
 */
public class DiplomaService {

    /**
     * Проверяет возможность получения красного диплома.
     *
     * @param recordBook зачетная книжка
     * @return true, если диплом красный
     */
    public boolean canGetRedDiploma(RecordBook recordBook) {
        int totalGrades = 0;
        int excellentCount = 0;

        for (Semester s : recordBook.getSemesters()) {
            for (Grade g : s.getGrades().values()) {
                totalGrades++;
                if (g == Grade.EXCELLENT) {
                    excellentCount++;
                }
                if (g == Grade.ENOUGH) {
                    return false;
                }
            }
            for (PassFail p : s.getPasses().values()) {
                if (p == PassFail.FAIL) {
                    return false;
                }
            }
        }

        if (totalGrades == 0) {
            return false;
        }

        double excellentRatio = (double) excellentCount / totalGrades;
        if (excellentRatio < 0.75) {
            return false;
        }

        Grade diplomaWork = recordBook.getDiplomWorkGrade();
        if (diplomaWork != null) {
            return diplomaWork == Grade.EXCELLENT;
        }
        return true;
    }
}