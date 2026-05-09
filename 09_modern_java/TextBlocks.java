package modernjava;

// ============================================================
// CONCEPT: Text Blocks (Java 15+)
// ============================================================
// Text blocks use triple quotes (""") to define multi-line
// string literals without manual escaping or concatenation.
// The compiler strips "incidental" leading whitespace, keeping
// only intentional indentation relative to the closing """.
// Line endings are normalised to \n regardless of the OS.
// ============================================================

public class TextBlocks {
    public static void main(String[] args) {

        // ── Old style: string concatenation — hard to read ────
        String oldJson =
            "{\n" +
            "  \"name\": \"Alice\",\n" +
            "  \"age\": 30,\n" +
            "  \"active\": true\n" +
            "}";
        System.out.println("-- Old JSON --");
        System.out.println(oldJson);

        // ── Text block equivalent — clean, no escaping needed ─
        String jsonBlock = """
                {
                  "name": "Alice",
                  "age": 30,
                  "active": true
                }
                """;
        System.out.println("-- Text Block JSON --");
        System.out.println(jsonBlock);

        // ── Incidental whitespace stripping ───────────────────
        // The closing """ sets the "re-indentation" column.
        // All content to the LEFT of that column is stripped.
        // Content to the RIGHT is kept as intentional indentation.
        String indented = """
                Line one
                  Line two (extra indent preserved)
                Line three
                """;
        System.out.println("-- Indentation preserved --");
        System.out.println(indented);

        // ── HTML template ────────────────────────────────────
        String html = """
                <html>
                  <body>
                    <h1>Hello, World!</h1>
                    <p>Text blocks make this readable.</p>
                  </body>
                </html>
                """;
        System.out.println("-- HTML --");
        System.out.println(html);

        // ── SQL query ────────────────────────────────────────
        String sql = """
                SELECT u.name, u.email, o.total
                FROM   users    u
                JOIN   orders   o ON o.user_id = u.id
                WHERE  u.active = true
                  AND  o.total  > 100
                ORDER BY o.total DESC
                """;
        System.out.println("-- SQL --");
        System.out.println(sql);

        // ── Trailing newline control ──────────────────────────
        // """ on its own line → includes a final \n
        // """ on the last content line → no trailing \n
        String noTrailingNewline = """
                no newline at end""";
        String withNewline = """
                with newline at end
                """;
        System.out.println("No trailing newline length: " + noTrailingNewline.length());
        System.out.println("With trailing newline length: " + withNewline.length());
        // → "with newline at end\n" is one character longer

        // ── Escape sequences still work inside text blocks ────
        String withTabs = """
                col1\tcol2\tcol3
                val1\tval2\tval3
                """;
        System.out.println("-- Tabs --");
        System.out.println(withTabs);

        // \s — space escape: prevents trailing whitespace stripping
        // Useful when you need intentional trailing spaces on a line
        String withSpaces = """
                padded   \s
                line     \s
                """;
        System.out.println("Last char of first line: '"
            + withSpaces.charAt(withSpaces.indexOf('\n') - 1) + "'"); // → ' '

        // \\ to get a literal backslash
        String path = """
                C:\\Users\\Alice\\Documents
                """;
        System.out.println("Path: " + path.strip());

        // ── String.formatted() — embed values (all Java versions) ──
        String name  = "Bob";
        int    score = 95;

        String report = """
                Student: %s
                Score:   %d
                Grade:   %s
                """.formatted(name, score, score >= 90 ? "A" : "B");
        System.out.println("-- Report --");
        System.out.println(report);

        // ── stripIndent() and translateEscapes() — utility methods ──
        // stripIndent(): programmatically remove incidental whitespace
        // translateEscapes(): process \\n → \n, \\t → \t, etc.
        String rawEscapes = "line1\\nline2\\ttabbed";
        System.out.println("Before translateEscapes: " + rawEscapes);
        System.out.println("After  translateEscapes: " + rawEscapes.translateEscapes());

        // ── When NOT to use text blocks ──────────────────────
        // → Short single-line strings: "Hello" is simpler than """ Hello """
        // → When the content has no indentation or multi-line structure
        // → When the content needs to be on one line for clarity
        System.out.println("\nText blocks shine for: JSON, HTML, SQL, XML, regex patterns.");
        System.out.println("They trade escape noise for readable structure.");
    }
}
