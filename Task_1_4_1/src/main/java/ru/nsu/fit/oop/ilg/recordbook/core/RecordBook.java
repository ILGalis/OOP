package ru.nsu.fit.oop.ilg.recordbook.core;

import java.util.ArrayList;
import java.util.List;

/**
 * Электронная зачетная книжка (хранилище данных).
 */
public class RecordBook {
    private final List<Semester> semesters;
    private boolean isPaidEducation;
    private Grade diplomWorkGrade;

    /**
     * Создает зачетную книжку.
     *
     * @param isPaidEducation платная ли форма обучения
     */
    public RecordBook(boolean isPaidEducation) {
        this.semesters = new ArrayList<>();
        this.isPaidEducation = isPaidEducation;
        this.diplomWorkGrade = null;
    }

    /**
     * Проверяет, платная ли форма обучения.
     *
     * @return true, если платная
     */
    public boolean isPaidEducation() {
        return isPaidEducation;
    }

    /**
     * Добавляет семестр.
     *
     * @param semester семестр
     */
    public void addSemester(Semester semester) {
        semesters.add(semester);
    }

    /**
     * Устанавливает оценку за ВКР.
     *
     * @param grade оценка
     */
    public void setDiplomWorkGrade(Grade grade) {
        this.diplomWorkGrade = grade;
    }

    /**
     * Возвращает список семестров.
     *
     * @return список семестров
     */
    public List<Semester> getSemesters() {
        return semesters;
    }

    /**
     * Возвращает оценку за ВКР.
     *
     * @return оценка за ВКР
     */
    public Grade getDiplomWorkGrade() {
        return diplomWorkGrade;
    }

    /**
     * Ищет семестр по номеру.
     *
     * @param number номер семестра
     * @return семестр или null
     */
    public Semester getSemester(int number) {
        for (Semester s : semesters) {
            if (s.getSemesterNumber() == number) {
                return s;
            }
        }
        return null;
    }
}