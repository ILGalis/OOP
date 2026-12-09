package ru.nsu.fit.oop.ilg.markdown.core;

public abstract class Element{
    public abstract String toMarkdown();

    public String toString(){
        return toMarkdown();
    }

    public abstract boolean equals(Object o);

    public abstract int hashCode();
}