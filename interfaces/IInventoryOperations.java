package interfaces;
import entity.*;

public interface IInventoryOperations {
    void addBook(Book b);
    Book getBook(int bNo);
    Book getBookById(String id);
    void remove(int bNo);
}