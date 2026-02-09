package aida.librarylite_api.patterns;

import aida.librarylite_api.model.*;

public class BookFactory {

    public static BookBase create(String type, String title, String author) {
        if ("ebook".equalsIgnoreCase(type)) {
            return new EBook(title, author);
        }
        if ("printed".equalsIgnoreCase(type)) {
            return new PrintedBook(title, author);
        }
        throw new IllegalArgumentException("Unknown book type");
    }
}