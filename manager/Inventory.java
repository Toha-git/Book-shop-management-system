package manager;
import entity.*;
import interfaces.*;
import java.util.ArrayList;

public class Inventory implements IInventoryOperations {

    private ArrayList<Book> books;

    public Inventory() {
        books = new ArrayList<>();
    }

    /** Appends a book to the inventory. */
    public void addBook(Book b) {
        books.add(b);
    }

    /** Replaces the book at the given index (used for updates). */
    public void setBook(int index, Book b) {
        if (index >= 0 && index < books.size()) {
            books.set(index, b);
        }
    }

    public Book getBook(int bNo) {
        if (bNo >= 0 && bNo < books.size()) {
            return books.get(bNo);
        }
        return null;
    }

    public Book getBookById(String id) {
        for (Book b : books) {
            if (b.getId().equals(id)) {
                return b;
            }
        }
        return null;
    }

    /** Returns the list index of the book with the given ID, or -1 if not found. */
    public int getIndexById(String id) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    public void remove(int bNo) {
        if (bNo >= 0 && bNo < books.size()) {
            books.remove(bNo);
        }
    }

    public void showInventory() {
        System.out.println("------------ Inventory Details --------------");
        for (Book b : books) {
            b.displayDetails();
        }
        System.out.println("-------------------------------------------");
    }

    public String toString() {
        StringBuilder allData = new StringBuilder();
        allData.append("------------ Inventory Details --------------\n");
        for (int i = 0; i < books.size(); i++) {
            allData.append("~~~~~~~~~~~~~~~~~~~~~~~~~~\n");
            allData.append("Product No: ").append(i).append("\n");
            allData.append(books.get(i).toString());
        }
        allData.append("-------------------------------------------\n");
        return allData.toString();
    }

    public ArrayList<Book> getAll() {
        return books;
    }
}
