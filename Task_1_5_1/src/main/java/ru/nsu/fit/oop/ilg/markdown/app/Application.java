package ru.nsu.fit.oop.ilg.markdown.app;

import ru.nsu.fit.oop.ilg.markdown.block.CodeBlock;
import ru.nsu.fit.oop.ilg.markdown.block.Heading;
import ru.nsu.fit.oop.ilg.markdown.block.Image;
import ru.nsu.fit.oop.ilg.markdown.block.Link;
import ru.nsu.fit.oop.ilg.markdown.block.Quote;
import ru.nsu.fit.oop.ilg.markdown.block.Task;
import ru.nsu.fit.oop.ilg.markdown.list.MarkdownList;
import ru.nsu.fit.oop.ilg.markdown.table.Table;
import ru.nsu.fit.oop.ilg.markdown.text.Text;

/** Демонстрация генерации Markdown. */
public class Application {

    /** Выводит примеры разметки. */
    public void run() {
        // 1. Заголовок
        System.out.println(new Heading(1, new Text("Генератор Markdown")));
        System.out.println();

        // 2. Форматирование текста
        System.out.println(
                "Это "
                        + new Text.Bold("жирный")
                        + ", "
                        + new Text.Italic("курсив")
                        + " и "
                        + new Text.Strikethrough("зачеркнутый")
                        + " текст.");
        System.out.println("А это " + new Text.Code("System.out.println()") + " код.");
        System.out.println();

        // 3. Списки
        MarkdownList list = new MarkdownList(false);
        list.addItem("Первый пункт");
        list.addItem(new Text.Bold("Второй пункт"));
        list.addItem("Третий пункт");
        System.out.println(list);
        System.out.println();

        // 4. Цитата
        System.out.println(new Quote(new Text("Знание — сила.")));
        System.out.println();

        // 5. Ссылки и картинки
        System.out.println(new Link(new Text("GitHub"), "https://github.com"));
        System.out.println(new Image("Логотип Java", "https://example.com/java.png"));
        System.out.println();

        // 6. Задачи
        System.out.println(new Task(true, new Text("Сделать лабораторную")));
        System.out.println(new Task(false, new Text("Получить зачет")));
        System.out.println();

        // 7. Блок кода
        System.out.println(
                new CodeBlock(
                        "java",
                        "public class Main {\n    public static void main(String[] args) {\n"
                                + "        System.out.println(\"Hello\");\n    }\n}"));
        System.out.println();

        // 8. Таблица из задания
        System.out.println("Таблица из задания:");
        Table.Builder tableBuilder =
                new Table.Builder()
                        .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                        .withRowLimit(8)
                        .addRow("Index", "Random");

        for (int i = 1; i <= 5; i++) {
            final var value = (int) (Math.random() * 10);
            if (value > 5) {
                tableBuilder.addRow(i, new Text.Bold(String.valueOf(value)));
            } else {
                tableBuilder.addRow(i, (int) (Math.random() * 10));
            }
        }
        System.out.println(tableBuilder.build());
    }
}
