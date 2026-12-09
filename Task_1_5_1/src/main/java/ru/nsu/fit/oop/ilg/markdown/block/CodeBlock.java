package ru.nsu.fit.oop.ilg.markdown.block;

import java.util.Objects;
import ru.nsu.fit.oop.ilg.markdown.core.Element;
public class CodeBlock extends Element{
    private final String language;
    private final String code;

    public CodeBlock(String code){
        this("",code);
    }

    public CodeBlock(String language,String code){
        this.language = language;
        this.code = code;
    }

    public String toMarkdown(){
        return "```" + language + "\n" + code + "\n```";
    }

    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CodeBlock codeBlock = (CodeBlock) o;
        return Objects.equals(language,codeBlock.language) && Objects.equals(code,codeBlock.code);
    }

    public int hashCode(){
        return Objects.hash(language,code);
    }
}