package manager;
import entity.*;
public class BookItem{
	private Book book;
	private double quantity;
	public BookItem(Book book, double quantity){
		setBook(book);
		setQuantity(quantity);
	}
    public void setBook(Book book){

		this.book = book;
	}
	public Book getBook(){

		return book;
	}
	public void setQuantity(double quantity){
		if(quantity>0){
			this.quantity = quantity;
		}
	}
	public double getQuantity(){
		return quantity;
	}
	public double getBill(){
		return book.getPrice()*quantity;
	}
	public void sellProduct(){
		book.sellQuantity(quantity);
	}
	public void showItem(){
		System.out.println(book.getId()+" | "+book.getName()+" | "+book.getPrice()+" | "+ quantity+ " | "+ getBill() );
	}
}
 