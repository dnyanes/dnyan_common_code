package org.example.java17features.textblocks;

public class TextBlocks {

    public static void main(String[] args) {

        String jsoString = """
                {
                    "question" : "What is query in React ?",
                    "quizId" : 3
                }
                """;

        String html = """
            <html>
                <head>
                    <title>Sample Page</title>
                </head>
                <body>
                    <h1>Hello, Text Blocks!</h1>
                    <p>This is a simple HTML snippet inside a Java text block.</p>
                </body>
            </html>
            """;

        System.out.println(jsoString);
        System.out.println(html);
    }
}
