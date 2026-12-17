package ru.nsu.fit.oop.ilg.markdown.list;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import ru.nsu.fit.oop.ilg.markdown.core.Element;
import ru.nsu.fit.oop.ilg.markdown.text.Text;

/** Маркированный или нумерованный список. */
public class MarkdownList extends Element {
    private final boolean isOrdered;
    private final List<Element> items;

    /** Создаёт список. */
    public MarkdownList(boolean isOrdered, List<Element> items) {
        this.isOrdered = isOrdered;
        this.items = items;
    }

    /** Создаёт список. */
    public MarkdownList(boolean isOrdered) {
        this(isOrdered, new ArrayList<>());
    }

    /** Добавляет пункт списка. */
    public void addItem(Element item) {
        items.add(item);
    }

    /** Добавляет пункт списка. */
    public void addItem(String text) {
        items.add(new Text(text));
    }

    @Override
    public String toMarkdown() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < items.size(); i++) {
            if (isOrdered) {
                sb.append(i + 1).append(". ");
            } else {
                sb.append("- ");
            }
            sb.append(items.get(i).toMarkdown()).append("\n");
        }
        return sb.toString().trim();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MarkdownList that = (MarkdownList) o;
        return isOrdered == that.isOrdered && Objects.equals(items, that.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isOrdered, items);
    }
}
