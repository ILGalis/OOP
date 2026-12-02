package ru.nsu.fit.oop.ilg.recordbook.core;

/**
 * Оценка в зачетной книжке (экзамены и диф. зачеты).
 */
public enum Grade {
    EXCELLENT(5),
    GOOD(4),
    ENOUGH(3),
    BAD(2);

    private final int value;

    /**
     * Создает оценку.
     *
     * @param value числовое значение
     */
    Grade(int value) {
        this.value = value;
    }

    /**
     * Возвращает числовое значение.
     *
     * @return значение
     */
    public int getValue() {
        return value;
    }
}