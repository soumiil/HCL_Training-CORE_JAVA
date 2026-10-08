package Lecture_16;

public class TextBlock {
    public static void main(String[] args) {
        // Traditional multi line string
        String message = "Hello Students\n" + "Welcome to java\n" + "Today we are learning text blocks";
        System.out.println(message);

        // Text block - java 15
        String message1 = """
                Hello Students
                Welcome to Java
                Today we are learning text blocks
                """;

        System.out.println(message1);

        String html = """
                <html>
                    <body>
                        <h1>Welcome to Java</h1>
                        <p>Learning Java 15 Text Block</p>
                    </body>
                </html>
                """;
        System.out.println(html);


        String name = "Soumil";
        int marks = 100;

        System.out.println("""
                Name : %s
                Marks: %d
                """.formatted(name, marks));
    }
}

/**
 * For multiple string use
 * No need to \n or concatenation anymore
 * They are specifically used in HTML, JSON, SQL, XML etc
 */
