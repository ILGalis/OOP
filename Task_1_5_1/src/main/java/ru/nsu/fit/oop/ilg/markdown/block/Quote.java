package ru.nsu.fit.oop.ilg.markdown.block;

import java.util.Objects;
import ru.nsu.fit.oop.ilg.markdown.core.Element;

/** Цитата. */
public class Quote extends Element {
    private final Element content;

    /** Создаёт цитату. */
    public Quote(Element content) {
        this.content = content;
    }

    @Override
    public String toMarkdown() {
        return "> " + content.toMarkdown();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Quote quote = (Quote) o;
        return Objects.equals(content, quote.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content);
    }
}
