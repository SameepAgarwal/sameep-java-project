package org.project.library.model;

import org.project.common.Identifiable;

public class Book implements Identifiable<String> {
    private static int counterStart = 101;
    private final String bookId;
    private String title, author;
    private String ISBN;
    private int publicationYear;
    private boolean isAvailable;

    public Book(){
        bookId = "B" + counterStart++;
        isAvailable = true;
    }

    public Book(String title, String author, String ISBN, int publicationYear) {
        bookId = "B" + counterStart++;
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
        this.publicationYear = publicationYear;
        isAvailable = true;
    }

    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String getId() {
        return ISBN;
    }


    public int getPublicationYear() {
        return publicationYear;
    }

    public boolean isAvailable() {
        if(this.isAvailable) return true;
        else return false;
    }

    public void markBorrowed(){
        this.isAvailable = false;
    }

    public void markReturned(){
        this.isAvailable = true;
    }

    private void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public String toString() {
        return "Book{" +
                "bookId='" + bookId + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", ISBN=" + ISBN +
                ", publicationYear=" + publicationYear +
                ", isAvailable=" + isAvailable +
                '}';
    }
}
