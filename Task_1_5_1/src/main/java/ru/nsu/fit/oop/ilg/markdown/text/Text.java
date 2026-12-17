package ru.nsu.fit.oop.ilg.markdown.text;

import java.util.Objects;
import ru.nsu.fit.oop.ilg.markdown.core.Element;

/** Обычный текст и варианты его оформления. */
public class Text extends Element {
    protected final String content;

    /** Создаёт текстовый элемент. */
    public Text(String content) {
        this.content = content;
    }

    @Override
    public String toMarkdown() {
        return content;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Text text = (Text) o;
        return Objects.equals(content, text.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content);
    }

    /** Полужирный текст. */
    public static class Bold extends Text {
        /** Создаёт текстовый элемент. */
        public Bold(String content) {
            super(content);
        }

        @Override
        public String toMarkdown() {
            return "**" + content + "**";
        }
    }

    /** Курсив. */
    public static class Italic extends Text {
        /** Создаёт текстовый элемент. */
        public Italic(String content) {
            super(content);
        }

        @Override
        public String toMarkdown() {
            return "*" + content + "*";
        }
    }

    /** Зачёркнутый текст. */
    public static class Strikethrough extends Text {
        /** Создаёт текстовый элемент. */
        public Strikethrough(String content) {
            super(content);
        }

        @Override
        public String toMarkdown() {
            return "~~" + content + "~~";
        }
    }

    /** Фрагмент кода внутри строки. */
    public static class Code extends Text {
        /** Создаёт текстовый элемент. */
        public Code(String content) {
            super(content);
        }

        @Override
        public String toMarkdown() {
            return "`" + content + "`";
        }
    }
}
