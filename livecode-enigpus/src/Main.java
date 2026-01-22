import console.InventorEnigpus;
import service.impl.InventoryServiceImpl;
import utils.BookCodeFormat;
import utils.InputHandler;

public class Main {
    public static void main(String[] args) {
        InventoryServiceImpl inventoryService = new InventoryServiceImpl();
        InputHandler inputHandler = new InputHandler();
        BookCodeFormat bookCodeFormat = new BookCodeFormat();

        new InventorEnigpus(inventoryService, inputHandler, bookCodeFormat).run();



    }
}