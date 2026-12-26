package edu.course.lab04.home;

import java.util.Objects;

public final class Book {
    private final String ISBN;
    private String title;

    public Book(String isbn) {
        ISBN = isbn;
    }

    // GETTERS

    public String getIsbn() {
        return ISBN;
    }

    public String getTitle() {
        return title;
    }

    // SETTERS

    public void setTitle(String title) {
        this.title = title;
    }

    // OVERRIDES

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Book book = (Book) o;
        return Objects.equals(ISBN, book.ISBN);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ISBN);
    }
}
