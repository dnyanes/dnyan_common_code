package org.example;

import java.io.*;

public class TryWithResourceExample {

    public static void main(String[] args) {

        String fileData = """ 
                Hello, my name is Dnyaneshwar.
                I have over 11 years of experience in software design, development, and implementation.
                My expertise lies in Java technologies and Spring frameworks.
                including Spring Boot, Spring MVC, Spring Batch, and microservices architecture.
                Over the years, I’ve worked on diverse domains such as capital markets and insurance, 
                delivering both web applications and batch processing solutions.
                Currently, I’m working as a Technical Lead at LTIMindtree, Pune.
                """;

        //File
        try (FileWriter writer = new FileWriter("E:/output.txt")) {
            writer.write(fileData);
            System.out.println("Data written successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }

        String filePath = "E:/output.txt";
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))){

            String line;

            int lineCount = 0;
            while ((line = reader.readLine()) != null){
                lineCount++;
                //System.out.println(line);

                String[] words = line.strip().split("\\s+");

                int wordCount = (line.strip().isBlank()) ? 0: words.length;

                System.out.println("Line " + lineCount + ": " + wordCount + " words");
            }
            System.out.println("Total number of lines: " + lineCount);
        } catch (IOException e){
            System.err.println("An error occurred : "+e.getMessage());
        }
    }
}
