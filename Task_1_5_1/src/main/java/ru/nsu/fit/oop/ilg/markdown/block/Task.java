package ru.nsu.fit.oop.ilg.markdown.block;

import java.util.Objects;
import ru.nsu.fit.oop.ilg.markdown.core.Element;
public class Task extends Element{
    private final boolean isCompleted;
    private final Element content;

    public Task(boolean isCompleted,Element content){
        this.isCompleted = isCompleted;
        this.content = content;
    }

    public String toMarkdown(){
        return (isCompleted ? "- [x] " : "- [ ] ") + content.toMarkdown();
    }

    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return isCompleted == task.isCompleted && Objects.equals(content,task.content);
    }

    public int hashCode(){
        return Objects.hash(isCompleted,content);
    }
}