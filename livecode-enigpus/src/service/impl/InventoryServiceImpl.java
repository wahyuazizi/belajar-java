package service.impl;

import entity.Book;
import entity.Magazine;
import entity.Novel;
import service.InventoryService;

import java.util.ArrayList;
import java.util.List;

public class InventoryServiceImpl implements InventoryService {
    private ArrayList<Book> books =  new ArrayList<>();
    private int idNovel=1;
    private int idMagazine=1;

    public InventoryServiceImpl() {
        this.addBook(new Magazine("Ini Judul", 2016, "2016-B-0001", "Weekly", 'B'));
        this.addBook(new Novel("Ini Novel", 2016, "2016-A-0001", "Co", "Com", 'A'));
    }

    @Override
    public Book addBook(Book book) {
        if (book instanceof Novel) {
            book.setId(idNovel++);
            books.add(book);
        }else{
            book.setId(idMagazine++);
            books.add(book);
        }

        return book;
    }

    @Override
    public List<Book> searchBookByTitle(String keyword) throws Exception {
        List<Book> booksTemp = new ArrayList<>();
        for(Book book:books){
            if(book.getTitle().toLowerCase().contains(keyword.toLowerCase())){
                booksTemp.add(book);
            }
        }
        if(booksTemp.isEmpty()){
            throw new Exception("Books coudln't be found");
        }
        return booksTemp;
    }

    @Override
    public Book updateBook(Book updateBook) throws Exception {
        for(int i=0; i < books.size(); i++){
            if(updateBook instanceof Magazine && books.get(i).getTempID().equals(updateBook.getTempID())){
                books.set(i,updateBook);
                return books.get(i);
            }
            if (updateBook instanceof Novel && books.get(i).getTempID().equals(updateBook.getTempID())) {
                books.set(i,updateBook);
                return books.get(i);
            }

        }
        throw new Exception("Books coudln't be found");
    }

    @Override
    public void deleteBook(String idBook) throws Exception {
        for (Book book : books) {
            if(book.getBookCode().contains(idBook)){
                books.remove(book);
                System.out.println("Delete book successfully");
                return;
            }
        }
        throw new Exception("Books coudln't be found");
    }

    @Override
    public List<Book> getAllBook() {
        if(!books.isEmpty()){
            return books;
        }else{
            System.out.println("Books couldn't be found");
        }
        return books;
    }
}
