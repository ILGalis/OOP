package ru.nsu.fit.oop.ilg.markdown.block;

import java.util.Objects;
import ru.nsu.fit.oop.ilg.markdown.core.Element;
import ru.nsu.fit.oop.ilg.markdown.text.Text;

/** Ссылка с подписью. */
public class Link extends Element {
    private final Element text;
    private final String url;

    /** Создаёт ссылку. */
    public Link(String url) {
        this.url = url;
        this.text = new Text(url);
    }

    /** Создаёт ссылку. */
    public Link(Element text, String url) {
        this.text = text;
        this.url = url;
    }

    @Override
    public String toMarkdown() {
        return "[" + text.toMarkdown() + "](" + url + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Link link = (Link) o;
        return Objects.equals(text, link.text) && Objects.equals(url, link.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(text, url);
    }
}
