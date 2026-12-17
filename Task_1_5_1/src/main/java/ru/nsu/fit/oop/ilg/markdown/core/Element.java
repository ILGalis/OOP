package ru.nsu.fit.oop.ilg.markdown.core;

/** Базовый элемент разметки Markdown. */
public abstract class Element {
    /** Возвращает разметку элемента. */
    public abstract String toMarkdown();

    @Override
    public String toString() {
        return toMarkdown();
    }

    @Override
    public abstract boolean equals(Object o);

    @Override
    public abstract int hashCode();
}
