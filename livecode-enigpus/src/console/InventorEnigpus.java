package console;

import entity.Book;
import entity.Magazine;
import entity.Novel;
import service.impl.InventoryServiceImpl;
import utils.BookCodeFormat;
import utils.InputHandler;

import java.util.List;

public class InventorEnigpus {
    private InventoryServiceImpl inventoryService = new InventoryServiceImpl();
    private InputHandler inputHandler;
    private BookCodeFormat codeFormat;

    public InventorEnigpus(InventoryServiceImpl inventoryService, InputHandler inputHandler, BookCodeFormat codeFormat) {
        this.inventoryService = inventoryService;
        this.inputHandler = inputHandler;
        this.codeFormat = codeFormat;
    }

    public void run(){
        while(true){
            showMenu();
            int choice = inputHandler.getInt("Choose an option (1-6): ");
            switch (choice){
                case 1:
                    char input = chooseCategory();
                    switch (input){
                        case 'A':
                            Book newNovel = addNovel();
                            createBookCode(newNovel);
                            System.out.println(newNovel);
                            break;
                        case 'B':
                            Book newMagazine = addMagazine();
                            createBookCode(newMagazine);
                            System.out.println(newMagazine);
                            break;
                        default:
                            System.out.println("Invalid input!");
                            break;
                    }
                    break;
                case 2:
                    showAllBooks();
                    break;
                case 3:
                    searchBookByTitle();
                    break;
                case 4:
                    char inputUpdate = chooseCategory();
                    switch (inputUpdate){
                        case 'A':
                            updateNovel();
                            break;
                        case 'B':
                            updateMagazine();
                            break;
                        default:
                            System.out.println("Invalid input!");
                            break;
                    }
                    break;
                case 5:
                    deleteBook();
                    break;
                case 6:
                    exit();
                    return;
                default:
                    System.out.println("Wrong choice");
                    break;
            }


        }
    }

    public void showMenu(){
        String menuFormat = """
                === Welcome to Enigpus ===
                1. Add New Book
                2. Show All Books
                3. Search Book by Title
                4. Update Book
                5. Delete Book
                6. Keluar
                """;
        System.out.println(menuFormat);
    }

    private char chooseCategory(){
        char inputChar = inputHandler.getChar("Choose a category (A for Novel and B for Magazine): ");
        return inputChar;
    }

    private String createBookCode(Book book){
        if(book instanceof Novel){
            String bookCode = codeFormat.formatCode(book.getPublicationYear(), ((Novel) book).getCategory(), book.getTempID());
            book.setBookCode(bookCode);
            return bookCode;
        }
        if (book instanceof Magazine){
            String bookCode = codeFormat.formatCode(book.getPublicationYear(), ((Magazine) book).getCategory(), book.getTempID());
            book.setBookCode(bookCode);
            return bookCode;
        }
        return null;
    }

//    Novel memiliki kode novel sebagai id, judul, penerbit, tahun terbit dan penulis.
    private Book addNovel(){
        String title = inputHandler.getString("Input Title: ");
        String publisher = inputHandler.getString("Input Publisher: ");
        int pubyear = inputHandler.getInt("Input Publication year: ");
        String author = inputHandler.getString("Input Author: ");
        char category = 'A';

        Book newBook = new Novel(title, pubyear, publisher, author, category);
        Book createBook = inventoryService.addBook(newBook);
        System.out.println("New Book added successfully");
//        System.out.println(createBook);
        return createBook;
    }

    //Majalah memiliki kode majalah sebagai id, judul, periode terbit (mingguan atau bulanan) dan tahun terbit.

    private Book addMagazine(){
        String title = inputHandler.getString("Input Title: ");
        String pubPeriod = inputHandler.getString("Input Publication Period (Weekly/Monthly): ");
        int pubYear = inputHandler.getInt("Input Publication Year: ");
        char category = 'B';

        Book newBook = new Magazine(title, pubYear, pubPeriod, category);
        Book createBook = inventoryService.addBook(newBook);
        System.out.println("New Book added successfully");
//        System.out.println(createBook);
        return createBook;
    }

    private void showAllBooks(){
        System.out.println("=== All Books in Enigpus ===");
        inventoryService.getAllBook().forEach(System.out::println);
    }

    private void searchBookByTitle(){
        String  title = inputHandler.getString("Input Title: ");
        try {
            List<Book> books = inventoryService.searchBookByTitle(title);
            System.out.println("Books Found Successfully");
            for(Book book : books){
                System.out.println(book);
            }
        }catch (Exception e){
            System.out.println("Book not found");
        }
    }


    public void updateNovel(){
        System.out.println("=== Update Novel Book ===");
        String idNovel = inputHandler.getString("Input ID to Update Novel: ");
        String title = inputHandler.getString("Update Title: ");
        String publisher = inputHandler.getString("Update Publisher: ");
        int pubyear = inputHandler.getInt("Update Publication year: ");
        String author = inputHandler.getString("Update Author: ");
        char category = inputHandler.getChar("Update Category: ");

//        String bookCode = codeFormat.formatCode(pubyear, category, idNovel);

        Book updatedBook = new Novel(title, pubyear, idNovel, publisher, author, category);

        try {
            Book bookUpdated = inventoryService.updateBook(updatedBook);
            System.out.println("Book Updated Successfully");
            System.out.println(bookUpdated);
        }catch (Exception e){
            System.out.println("Book not found");
        }
    }

    public void updateMagazine(){
        System.out.println("=== Update Magazine ===");
        String idMagazine =  inputHandler.getString("Input ID to Update Magazine: ");
        String title = inputHandler.getString("Update Title: ");
        String pubPeriod = inputHandler.getString("Update Publication Period (Weekly/Monthly): ");
        int pubYear = inputHandler.getInt("Update Publication Year: ");
        char category = 'B';

//        String  bookCode = codeFormat.formatCode(pubYear, category, idMagazine);

        Book updatedBook = new Magazine(title, pubYear, idMagazine, pubPeriod, category);

        try {
            Book bookUpdated = inventoryService.updateBook(updatedBook);
            System.out.println("Book Updated Successfully");
            System.out.println(bookUpdated);
        }catch (Exception e){
            System.out.println("Book not found");
        }
    }

    public void deleteBook(){
        String deleteID = inputHandler.getString("Input Book Code to Delete: ");
        try {
            inventoryService.deleteBook(deleteID);
        } catch (Exception e) {
            System.out.println(e.getMessage());;
        }
    }

    public void exit(){
        System.out.println("=== Thank You! ===");
    }
}
