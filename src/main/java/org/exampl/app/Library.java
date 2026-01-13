package org.exampl.app;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private final List<Book> bookCatalog = new ArrayList<>();

    public void addBook(Book book) {
        if (book == null){
            throw new IllegalArgumentException("Книга не може бути null");
        }
        if(book.getAuthor() == null || book.getTitle() == null){
            throw new IllegalArgumentException("Автор і назва повинні бути заповнені");
        }
       bookCatalog.add(book);
    }

    public boolean removeBook(Book book) {
        if(book == null) {
            return false;
        }
        return bookCatalog.remove(book);
    }

    public List<Book> getBooks() {
         return bookCatalog;
    }

    public int getBookCount() {
        return bookCatalog.size();
    }
}
