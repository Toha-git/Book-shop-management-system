package manager;
import entity.*;
public class Cart{
	private BookItem[] bookItems;
	public Cart(){
		bookItems = new BookItem[1000];
	}
	public Cart(int size){
		bookItems = new BookItem[size];
	}
	public boolean addProduct(int itemNo, Book b, double quantity){
		if(itemNo >= 0 && itemNo < bookItems.length && b.getQuantity() >= quantity){
			bookItems[itemNo] = new BookItem(b, quantity);
			return true;
		}
		else{
			b.displayDetails();
			System.out.println("Out of Stock for Quantity : " + quantity);
		}
		return false;
	}
	
	public BookItem getProduct(int itemNo){
		return bookItems[itemNo];
	}
	public void remove(int itemNo){
		bookItems[itemNo] = null;
	}
	
	public void showCart(){
		System.out.println("------------ Cart Details --------------");
		double totalCost = 0;
		for(BookItem item : bookItems){
			if(item!=null){
				totalCost += item.getBill();
				item.showItem();
			}
		}
		System.out.println("-------------------------------------------");
		System.out.println("# Total Bill: "+totalCost);
		System.out.println("-------------------------------------------");
	
	}
	
	public void confirmOrder(){
		showCart();
		for(BookItem item : bookItems){
			if(item!=null){
				item.sellProduct();
			}
		}
	}
}
