package service;

import entity.Book;

import java.util.List;

public interface InventoryService {

    Book addBook(Book book);
    List<Book> searchBookByTitle(String keyword) throws Exception;
    Book updateBook(Book book) throws Exception;
    void deleteBook(String idBook) throws Exception;
    List<Book> getAllBook();
}
