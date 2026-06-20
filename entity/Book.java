package entity;

public abstract class Book {

	private String id;
	private String name;
	private String author;
	private String edition;
	private int pages;
	private String language;
	private double price;
	private double quantity;

	public Book() {}

	public Book(String id, String name, String author, String edition, int pages, String language, double price) {
		setId(id);
		setName(name);
		setAuthor(author);
		setEdition(edition);
		setPages(pages);
		setLanguage(language);
		setPrice(price);
	}

	public Book(String id, String name, String author, String edition, int pages, String language, double price, double quantity) {
		setId(id);
		setName(name);
		setAuthor(author);
		setEdition(edition);
		setPages(pages);
		setLanguage(language);
		setPrice(price);
		setQuantity(quantity);
	}

	public void setId(String id) {
		if (id.length() >= 3) {
			this.id = id;
		} else {
			System.out.println("Invalid Book Id");
		}
	}

	public String getId() {
		return id;
	}

	public void setName(String name) {
		if (!name.isEmpty()) {
			this.name = name;
		} else {
			System.out.println("Invalid Book Name");
		}
	}

	public String getName() { return name; }

	public void setAuthor(String author) {
		if (!author.isEmpty()) {
			this.author = author;
		} else {
			System.out.println("Invalid Book Author");
		}
	}

	public String getAuthor() { return author; }

	public void setEdition(String edition) {
		if (!edition.isEmpty()) {
			this.edition = edition;
		} else {
			System.out.println("Invalid Book Edition");
		}
	}

	public String getEdition() { return edition; }

	public void setPages(int pages) {
		if (pages >= 0) {
			this.pages = pages;
		} else {
			System.out.println("Invalid Book pages");
		}
	}

	public int getPages() { return pages; }

	public void setLanguage(String language) {
		if (!language.isEmpty()) {
			this.language = language;
		} else {
			System.out.println("Invalid Book language");
		}
	}

	public String getLanguage() { return language; }

	public void setPrice(double price) {
		if (price >= 0) {
			this.price = price;
		} else {
			System.out.println("Invalid Book Price");
		}
	}

	public double getPrice() {
		return price;
	}

	public void setQuantity(double quantity) {
		if (quantity >= 0) {
			this.quantity = quantity;
		} else {
			System.out.println("Invalid Book Quantity");
		}
	}

	public double getQuantity() {
		return quantity;
	}

	public void addQuantity(double quantity) {
		this.quantity += quantity;
	}

	public void sellQuantity(double quantity) {
		if (quantity <= this.quantity) {
			this.quantity -= quantity;
		} else {
			System.out.println("Not enough book available");
		}
	}

	public abstract void displayDetails();

	public abstract String toString();
}