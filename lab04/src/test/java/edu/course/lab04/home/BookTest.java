package edu.course.lab04.home;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {
    Book book1;
    Book book2;

    @BeforeEach
    void setUp() {
        this.book1 = new Book("asddasfasf");
        this.book1.setTitle("asda");

        this.book2 = new Book("asdasfasf");
        this.book2.setTitle("asdasf");
    }

    @Test
    void getIsbn() {
        assertEquals("asddasfasf", book1.getIsbn());
    }

    @Test
    void getTitle() {
        assertEquals("asda", book1.getTitle());
    }

    @Test
    void setTitle() {
        book1.setTitle("lsas");
        assertEquals("lsas", book1.getTitle());
    }

    @Test
    void testEquals() {
        assertNotEquals(book1, book2);

    }

    @Test
    void testHashCode() {
        assertNotEquals(book1.hashCode(), book2.hashCode());
    }
}