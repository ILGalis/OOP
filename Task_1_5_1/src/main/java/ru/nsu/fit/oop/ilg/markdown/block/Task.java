package ru.nsu.fit.oop.ilg.markdown.block;

import java.util.Objects;
import ru.nsu.fit.oop.ilg.markdown.core.Element;

/** Пункт списка задач. */
public class Task extends Element {
    private final boolean isCompleted;
    private final Element content;

    /** Создаёт задачу. */
    public Task(boolean isCompleted, Element content) {
        this.isCompleted = isCompleted;
        this.content = content;
    }

    @Override
    public String toMarkdown() {
        return (isCompleted ? "- [x] " : "- [ ] ") + content.toMarkdown();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Task task = (Task) o;
        return isCompleted == task.isCompleted && Objects.equals(content, task.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isCompleted, content);
    }
}
