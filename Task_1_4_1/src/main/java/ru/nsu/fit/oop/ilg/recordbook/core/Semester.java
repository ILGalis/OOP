package ru.nsu.fit.oop.ilg.recordbook.core;

import java.util.HashMap;
import java.util.Map;

/**
 * Семестр с оценками и зачетами.
 */
public class Semester {
    private final int semesterNumber;
    private final Map<Subject, Grade> grades;
    private final Map<Subject, PassFail> passes;

    /**
     * Создает семестр.
     *
     * @param semesterNumber номер семестра
     */
    public Semester(int semesterNumber) {
        this.semesterNumber = semesterNumber;
        this.grades = new HashMap<>();
        this.passes = new HashMap<>();
    }

    /**
     * Добавляет оценку (для экзаменов и диф. зачетов).
     *
     * @param subject дисциплина
     * @param grade   оценка
     */
    public void addGrade(Subject subject, Grade grade) {
        grades.put(subject, grade);
    }

    /**
     * Добавляет результат зачета.
     *
     * @param subject дисциплина
     * @param pass    результат
     */
    public void addPass(Subject subject, PassFail pass) {
        passes.put(subject, pass);
    }

    /**
     * Возвращает номер семестра.
     *
     * @return номер
     */
    public int getSemesterNumber() {
        return semesterNumber;
    }

    /**
     * Возвращает оценки семестра.
     *
     * @return оценки
     */
    public Map<Subject, Grade> getGrades() {
        return grades;
    }

    /**
     * Возвращает зачеты семестра.
     *
     * @return зачеты
     */
    public Map<Subject, PassFail> getPasses() {
        return passes;
    }
}