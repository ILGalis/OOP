package ru.nsu.fit.oop.ilg.markdown.text;

import java.util.Objects;

import ru.nsu.fit.oop.ilg.markdown.core.Element;

public class Text extends Element{
    protected final String content;

    public Text(String content){
        this.content = content;
    }

    public String toMarkdown(){
        return content;
    }

    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        if(o == null || getClass() != o.getClass()){
            return false;
        }
        Text text = (Text) o;
        return Objects.equals(content, text.content);
    }

    public int hashCode(){
        return Objects.hash(content);
    }

    public static class Bold extends Text{
        public Bold(String content){
            super(content);
        }

        public String toMarkdown(){
            return "**" + content + "**";
        }
    }

    public static class Italic extends Text{
        public Italic(String content){
            super(content);
        }

        public String toMarkdown(){
            return "*" + content + "*";
        }
    }

    public static class Strikethrough extends Text{
        public Strikethrough(String content){
            super(content);
        }

        public String toMarkdown(){
            return "~~" + content + "~~";
        }
    }

    public static class Code extends Text{
        public Code(String content){
            super(content);
        }

        public String toMarkdown(){
            return "`" + content + "`";
        }
    }
}