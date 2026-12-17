package ru.nsu.fit.oop.ilg.markdown.block;

import java.util.Objects;
import ru.nsu.fit.oop.ilg.markdown.core.Element;

/** Изображение с альтернативным текстом. */
public class Image extends Element {
    private final String altText;
    private final String url;

    /** Создаёт изображение. */
    public Image(String altText, String url) {
        this.altText = altText;
        this.url = url;
    }

    @Override
    public String toMarkdown() {
        return "![" + altText + "](" + url + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Image image = (Image) o;
        return Objects.equals(altText, image.altText) && Objects.equals(url, image.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(altText, url);
    }
}
