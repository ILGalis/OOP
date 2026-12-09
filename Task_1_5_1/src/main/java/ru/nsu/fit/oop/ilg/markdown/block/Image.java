package ru.nsu.fit.oop.ilg.markdown.block;

import java.util.Objects;
import ru.nsu.fit.oop.ilg.markdown.core.Element;

public class Image extends Element{
    private final String altText;
    private final String url;

    public Image(String altText,String url){
        this.altText = altText;
        this.url = url;
    }

    public String toMarkdown(){
        return "![" + altText + "](" + url + ")";
    }

    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Image image = (Image) o;
        return Objects.equals(altText,image.altText) && Objects.equals(url,image.url);
    }

    public int hashCode(){
        return Objects.hash(altText,url);
    }
}