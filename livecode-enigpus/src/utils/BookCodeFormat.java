package utils;

import entity.Book;
import entity.Magazine;
import entity.Novel;

public class BookCodeFormat {

    public BookCodeFormat() {

    }

    public String formatCode(int publicationYear, char category, int idBook) {
        String code = "";
        code = String.format(publicationYear + "-" + category + "-" + formatID(idBook));
        return code;
    }

    public String formatID(int idBook){
        String idFormat = String.format("%04d", idBook);
        return idFormat;
    }
}
