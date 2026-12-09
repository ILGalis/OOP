package ru.nsu.fit.oop.ilg.markdown.block;

import java.util.Objects;
import ru.nsu.fit.oop.ilg.markdown.core.Element;

public class Quote extends Element{
    private final Element content;
    public Quote(Element content){
        this.content = content;
    }

    public String toMarkdown(){
        return "> " + content.toMarkdown();
    }

    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Quote quote = (Quote) o;
        return Objects.equals(content,quote.content);
    }

    public int hashCode(){
        return Objects.hash(content);
    }
}