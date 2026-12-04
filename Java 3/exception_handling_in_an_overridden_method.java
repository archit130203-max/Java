package com.company;


import java.io.IOException;
import java.io.FileNotFoundException;

class FileProcessor {

    void process() throws IOException {
        System.out.println("Processing file");
    }

    void process(String filename) throws IOException {
        System.out.println("Processing: " + filename);
    }

    void process(String filename, String mode)
            throws IOException {
        System.out.println("File: " + filename);
        System.out.println("Mode: " + mode);
    }
}

class TextProcessor extends FileProcessor {

    @Override
    void process() {
        System.out.println("Processing text file");
    }
}

class ImageProcessor extends FileProcessor {

    @Override
    void process() throws FileNotFoundException {
        System.out.println("Processing image file");
    }
}

public class exception_handling_in_an_overridden_method {
    public static void main(String[] args) {

        FileProcessor f1 = new TextProcessor();
        FileProcessor f2 = new ImageProcessor();

        try {
            f1.process();
            f2.process();

            f1.process("notes.txt");
            f2.process("photo.jpg", "High Quality");

        } catch (IOException e) {
            System.out.println("File error: " + e);
        }
    }
}

