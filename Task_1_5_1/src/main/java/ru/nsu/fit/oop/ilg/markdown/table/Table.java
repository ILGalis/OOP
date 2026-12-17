package ru.nsu.fit.oop.ilg.markdown.table;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import ru.nsu.fit.oop.ilg.markdown.core.Element;
import ru.nsu.fit.oop.ilg.markdown.text.Text;

/** Таблица с выравниванием столбцов. */
public class Table extends Element {
    public static final String ALIGN_LEFT = ":---";
    public static final String ALIGN_RIGHT = "---:";
    public static final String ALIGN_CENTER = ":---:";
    private final List<List<Element>> rows;
    private final List<String> alignments;

    private Table(List<List<Element>> rows, List<String> alignments) {
        this.rows = rows;
        this.alignments = alignments;
    }

    @Override
    public String toMarkdown() {
        StringBuilder sb = new StringBuilder();
        if (!rows.isEmpty()) {
            sb.append(buildRow(rows.get(0)));
            sb.append("\n");
            sb.append("|");
            for (String align : alignments) {
                sb.append(" ").append(align).append(" |");
            }
            sb.append("\n");
            for (int i = 1; i < rows.size(); i++) {
                sb.append(buildRow(rows.get(i)));
                sb.append("\n");
            }
        }
        return sb.toString().trim();
    }

    private String buildRow(List<Element> row) {
        StringBuilder sb = new StringBuilder("|");
        for (Element cell : row) {
            sb.append(" ").append(cell.toMarkdown()).append(" |");
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Table table = (Table) o;
        return Objects.equals(rows, table.rows) && Objects.equals(alignments, table.alignments);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rows, alignments);
    }

    /** Пошаговое создание таблицы. */
    public static class Builder {
        private final List<List<Element>> rows = new ArrayList<>();
        private List<String> alignments = new ArrayList<>();
        private int rowLimit = -1;

        /** Задаёт выравнивание столбцов. */
        public Builder withAlignments(String... aligns) {
            this.alignments = Arrays.asList(aligns);
            return this;
        }

        /** Ограничивает число строк с учётом заголовка. */
        public Builder withRowLimit(int limit) {
            this.rowLimit = limit;
            return this;
        }

        /** Добавляет строку, если лимит ещё не достигнут. */
        public Builder addRow(Object... cells) {
            if (rowLimit != -1 && rows.size() >= rowLimit) {
                return this;
            }
            List<Element> row = new ArrayList<>();
            for (Object cell : cells) {
                if (cell instanceof Element) {
                    row.add((Element) cell);
                } else {
                    row.add(new Text(String.valueOf(cell)));
                }
            }
            rows.add(row);
            if (alignments.isEmpty()) {
                for (int i = 0; i < row.size(); i++) {
                    alignments.add(ALIGN_LEFT);
                }
            }
            return this;
        }

        /** Создаёт таблицу из накопленных строк. */
        public Table build() {
            return new Table(rows, alignments);
        }
    }
}
