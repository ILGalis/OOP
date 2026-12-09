package ru.nsu.fit.oop.ilg.markdown.block;
import java.util.Objects;
import ru.nsu.fit.oop.ilg.markdown.core.Element;
import ru.nsu.fit.oop.ilg.markdown.text.Text;

public class Link extends Element{
    private final Element text;
    private final String url;

    public Link(String url){
        this.url = url;
        this.text = new Text(url);
    }

    public Link(Element text,String url){
        this.text = text;
        this.url = url;
    }

    public String toMarkdown(){
        return "[" + text.toMarkdown() + "](" + url + ")";
    }

    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Link link = (Link) o;
        return Objects.equals(text,link.text) && Objects.equals(url,link.url);
    }

    public int hashCode(){
        return Objects.hash(text,url);
    }
}