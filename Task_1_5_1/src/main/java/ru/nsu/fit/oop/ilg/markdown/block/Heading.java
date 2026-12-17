package ru.nsu.fit.oop.ilg.markdown.block;

import java.util.Objects;
import ru.nsu.fit.oop.ilg.markdown.core.Element;

/** Заголовок заданного уровня. */
public class Heading extends Element {
    private final int level;
    private final Element content;

    /** Создаёт заголовок. */
    public Heading(int level, Element content) {
        this.level = level;
        this.content = content;
    }

    @Override
    public String toMarkdown() {
        return "#".repeat(level) + " " + content.toMarkdown();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Heading heading = (Heading) o;
        return level == heading.level && Objects.equals(content, heading.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(level, content);
    }
}
