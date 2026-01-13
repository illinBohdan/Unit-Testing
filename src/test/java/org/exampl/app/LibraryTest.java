package org.exampl.app;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LibraryTest {

    private Library library;


    @BeforeEach
    void setUp() {
        library = new Library();
    }

    @Test
    @DisplayName("addBook(): should add a valid book to the catalog")
    void addBook_shouldAddBookToCatalog() {
        Book book = new Book("Колонія", "Макс Кідрук");
        library.addBook(book);
        assertEquals(1, library.getBookCount());
        assertTrue(library.getBooks().contains(book));
    }

    @Test
    @DisplayName("addBook(): should throw exception when book is null")
    void addBook_shouldThrowException_whenBookIsNull() {
        assertThrows(IllegalArgumentException.class, () -> library.addBook(null));
    }

    @Test
    @DisplayName("addBook(): should throw exception when title is null")
    void addBook_shouldThrowException_whenBookAuthorIsNull() {
        Book book = new Book(null, "Макс Кідрук");
        assertThrows(IllegalArgumentException.class, () -> library.addBook(book));
    }

    @Test
    @DisplayName("addBook(): should throw exception when author is null")
    void addBook_shouldThrowException_whenBookTitleIsNull() {
        Book book = new Book("Колонія", null);
        assertThrows(IllegalArgumentException.class, () -> library.addBook(book));
    }


    @Test
    @DisplayName("removeBook(): should remove an existing book from the catalog")
    void removeBook_shouldRemoveBookFromCatalog() {
        Book book = new Book("Колонія", "Макс Кідрук");
        library.addBook(book);

        boolean result = library.removeBook(book);

        assertTrue(result);
        assertEquals(0, library.getBookCount());
        assertFalse(library.getBooks().contains(book));
    }

    @Test
    @DisplayName("removeBook(): should return false when book is not in catalog")
    void removeBook_shouldReturnFalse_whenBookNotInCatalog() {
        Book book = new Book("Колонія", "Макс Кідрук");

        boolean result = library.removeBook(book);

        assertFalse(result);
        assertEquals(0, library.getBookCount());
    }

    @Test
    @DisplayName("removeBook(): should return false when book is null")
    void removeBook_shouldReturnFalse_whenBookIsNull() {
        boolean result = library.removeBook(null);

        assertFalse(result);
        assertEquals(0, library.getBookCount());
    }

    @Test
    @DisplayName("getBooks(): should return an empty list when no books are added")
    void getBooks_shouldReturnEmptyList_whenBookListEmpty() {
        List<Book> books = library.getBooks();

        assertTrue(books.isEmpty());
        assertEquals(0, books.size());
    }

    @Test
    @DisplayName("getBooks(): should return all added books")
    void getBooks_shouldReturnAllBooks() {
        Book book1 = new Book("Колонія", "Макс Кідрук");
        Book book2 = new Book("Доки світло не згасне назавжди", "Макс Кідрук");

        library.addBook(book1);
        library.addBook(book2);

        List<Book> books = library.getBooks();

        assertEquals(2, books.size());
        assertTrue(books.contains(book1));
        assertTrue(books.contains(book2));
    }

    @Test
    @DisplayName("getBookCount(): should return 0 when no books are added")
    void getBookCount_shouldReturnZero_whenNoBooksAdded() {
        assertEquals(0, library.getBookCount());
    }

    @Test
    @DisplayName("getBookCount(): should return correct number when multiple books are added")
    void getBookCount_shouldReturnCorrectNumber_whenMultipleBooksAdded() {
        Book book1 = new Book("Колонія", "Макс Кідрук");
        Book book2 = new Book("Доки світло не згасне назавжди", "Макс Кідрук");

        library.addBook(book1);
        library.addBook(book2);

        assertEquals(2, library.getBookCount());
    }

    @Test
    @DisplayName("getBookCount(): should decrease after removing a book")
    void getBookCount_shouldDecrease_whenBookRemoved() {
        Book book1 = new Book("Колонія", "Макс Кідрук");
        Book book2 = new Book("Доки світло не згасне назавжди", "Макс Кідрук");

        library.addBook(book1);
        library.addBook(book2);

        library.removeBook(book1);

        assertEquals(1, library.getBookCount());
    }
}