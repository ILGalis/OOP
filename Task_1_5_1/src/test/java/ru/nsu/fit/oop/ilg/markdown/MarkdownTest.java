package ru.nsu.fit.oop.ilg.markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import ru.nsu.fit.oop.ilg.markdown.block.CodeBlock;
import ru.nsu.fit.oop.ilg.markdown.block.Heading;
import ru.nsu.fit.oop.ilg.markdown.block.Image;
import ru.nsu.fit.oop.ilg.markdown.block.Link;
import ru.nsu.fit.oop.ilg.markdown.block.Quote;
import ru.nsu.fit.oop.ilg.markdown.block.Task;
import ru.nsu.fit.oop.ilg.markdown.core.Element;
import ru.nsu.fit.oop.ilg.markdown.list.MarkdownList;
import ru.nsu.fit.oop.ilg.markdown.table.Table;
import ru.nsu.fit.oop.ilg.markdown.text.Text;

/** Проверки разметки, сравнения элементов и демонстрационного вывода. */
class MarkdownTest {
    private final Text label = new Text("A");

    private void checkEquality(Element a, Element b, Element different) {
        assertEquals(a, b);
        assertEquals(b, a);
        assertTrue(a.equals(a));
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, null);
        assertNotEquals(a, "A");
        assertNotEquals(a, different);
    }

    @Test
    void textStyles() {
        assertEquals("A", label.toMarkdown());
        assertEquals("**A**", new Text.Bold("A").toString());
        assertEquals("*A*", new Text.Italic("A").toString());
        assertEquals("~~A~~", new Text.Strikethrough("A").toString());
        assertEquals("`A`", new Text.Code("A").toString());
        checkEquality(label, new Text("A"), new Text("B"));
        assertNotEquals(label, new Text.Bold("A"));
    }

    @Test
    void headingWithFormatting() {
        assertEquals("### **A**", new Heading(3, new Text.Bold("A")).toString());
        checkEquality(new Heading(1, label), new Heading(1, new Text("A")), new Heading(2, label));
        assertNotEquals(new Heading(1, label), new Heading(1, new Text("B")));
    }

    @Test
    void quoteWithLink() {
        assertEquals("> [A](url)", new Quote(new Link(label, "url")).toString());
        checkEquality(new Quote(label), new Quote(new Text("A")), new Quote(new Text("B")));
    }

    @Test
    void tasks() {
        assertEquals("- [x] A", new Task(true, label).toString());
        assertEquals("- [ ] A", new Task(false, label).toString());
        checkEquality(new Task(true, label), new Task(true, new Text("A")), new Task(false, label));
        assertNotEquals(new Task(true, label), new Task(true, new Text("B")));
    }

    @Test
    void linkLabels() {
        assertEquals("[url](url)", new Link("url").toString());
        assertEquals("[**A**](url)", new Link(new Text.Bold("A"), "url").toString());
        checkEquality(
                new Link(label, "url"), new Link(new Text("A"), "url"), new Link(label, "other"));
        assertNotEquals(new Link(label, "url"), new Link("url"));
    }

    @Test
    void images() {
        assertEquals("![A](url)", new Image("A", "url").toString());
        checkEquality(new Image("A", "url"), new Image("A", "url"), new Image("B", "url"));
        assertNotEquals(new Image("A", "url"), new Image("A", "other"));
    }

    @Test
    void codeBlocks() {
        assertEquals("```\nx\n```", new CodeBlock("x").toString());
        assertEquals("```java\nx\ny\n```", new CodeBlock("java", "x\ny").toString());
        checkEquality(new CodeBlock("x"), new CodeBlock("", "x"), new CodeBlock("java", "x"));
        assertNotEquals(new CodeBlock("x"), new CodeBlock("y"));
    }

    @Test
    void lists() {
        MarkdownList plain = new MarkdownList(false);
        assertEquals("", plain.toString());
        checkEquality(plain, new MarkdownList(false), new MarkdownList(true));
        for (boolean ordered : new boolean[] {false, true}) {
            MarkdownList list = new MarkdownList(ordered);
            list.addItem("A");
            list.addItem(new Text.Bold("B"));
            assertEquals(ordered ? "1. A\n2. **B**" : "- A\n- **B**", list.toString());
            assertNotEquals(list, new MarkdownList(ordered));
        }
    }

    @Test
    void emptyAndLimitedTables() {
        assertEquals("", new Table.Builder().build().toString());
        assertEquals("", new Table.Builder().withRowLimit(0).addRow("X").build().toString());
        Table table =
                new Table.Builder()
                        .withRowLimit(2)
                        .addRow("A", "B")
                        .addRow(1, new Text.Bold("2"))
                        .addRow(3, 4)
                        .build();
        assertEquals("| A | B |\n| :--- | :--- |\n| 1 | **2** |", table.toString());
    }

    @Test
    void tableAlignment() {
        Table table =
                new Table.Builder()
                        .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_CENTER)
                        .addRow("A", "B")
                        .build();
        assertEquals("| A | B |\n| ---: | :---: |", table.toString());
        Table first = new Table.Builder().addRow("A").build();
        checkEquality(
                first,
                new Table.Builder().addRow(label).build(),
                new Table.Builder().addRow("B").build());
        assertNotEquals(
                first, new Table.Builder().withAlignments(Table.ALIGN_RIGHT).addRow("A").build());
    }

    @Test
    void mainRunsApplication() {
        PrintStream original = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setOut(output);
            Main.main(new String[0]);
        } finally {
            System.setOut(original);
        }
        String result = bytes.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
        assertTrue(result.startsWith("# Генератор Markdown\n"));
        assertTrue(result.contains("| Index | Random |\n| ---: | :--- |\n"));
        for (int i = 1; i <= 5; i++) {
            assertTrue(result.contains("| " + i + " | "));
        }
    }
}
