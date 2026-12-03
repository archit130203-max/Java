package com.company;


import java.util.ArrayList;

class Book {
    String isbn;
    String title;
    String author;
    double price;

    Book(String isbn, String title, String author, double price) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void display() {
        System.out.println(isbn + " | " + title + " | "
                + author + " | " + price);
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book b) {
        for (Book book : books) {
            if (book.isbn.equals(b.isbn)) {
                System.out.println("Book already exists");
                return;
            }
        }

        books.add(b);
        System.out.println("Book added successfully");
    }

    public void searchBook(String isbn) {
        for (Book b : books) {
            if (b.isbn.equals(isbn)) {
                System.out.println("Book Found:");
                b.display();
                return;
            }
        }

        System.out.println("Book not found");
    }

    public void removeBook(String isbn) {
        for (Book b : books) {
            if (b.isbn.equals(isbn)) {
                books.remove(b);
                System.out.println("Book removed");
                return;
            }
        }

        System.out.println("Book not found");
    }

    public void displayBooks() {
        for (Book b : books) {
            b.display();
        }
    }

    public class Question4 {
        public static void main(String[] args) {
            Library l = new Library();

            l.addBook(new Book("B101", "Java", "James", 400));
            l.addBook(new Book("B102", "Python", "Guido", 500));
            l.addBook(new Book("B103", "C++", "Bjarne", 350));

            System.out.println("\nSearching Book:");
            l.searchBook("B102");

            System.out.println("\nRemoving Book:");
            l.removeBook("B101");

            System.out.println("\nRemaining Books:");
            l.displayBooks();
        }
    }
}
