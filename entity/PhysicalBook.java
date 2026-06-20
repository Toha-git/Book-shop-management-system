package entity;

public class PhysicalBook extends Book {
    private double height;
    private double width;
    private double thickness;
    private double weight;

    public PhysicalBook() {
        super();
    }
    public PhysicalBook(String id,String name,String author, String edition, int pages,String language, double price,double height, double width, double thickness, double weight) {
        super(id, name, author, edition, pages, language, price);
        setHeight(height);
        setWidth(width);
        setThickness(thickness);
        setWeight(weight);
    }
    public PhysicalBook(String id, String name, String author, String edition, int pages, String language,double price,double quantity,double height, double width, double thickness, double weight) {
        super(id, name, author, edition, pages, language, price, quantity);
        setHeight(height);
        setWidth(width);
        setThickness(thickness);
        setWeight(weight);
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getWidth() {
        return width;
    }

    public void setThickness(double thickness) {
        this.thickness = thickness;
    }

    public double getThickness() {
        return thickness;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    	@Override
	public void displayDetails(){
		System.out.println("Id: "+super.getId());
		System.out.println("Name: "+super.getName());
        System.out.println("Author: "+super.getAuthor());
        System.out.println("Edition: "+super.getEdition());
        System.out.println("Pages: "+super.getPages());
        System.out.println("Language: "+super.getLanguage());
		System.out.println("Price: "+super.getPrice());
        System.out.println("Height: "+height+" cm");
        System.out.println("Width: "+width+" cm");
        System.out.println("Thickness: "+thickness+" cm");
        System.out.println("Weight: "+weight+" gm");
	}
        @Override
    public String toString() {
        String data = "";
        data += "Id: "+super.getId()+"\n";
		data += "Name: "+super.getName()+"\n";
        data += "Author: "+super.getAuthor()+"\n";
        data += "Edition: "+super.getEdition()+"\n";
        data += "Pages: "+super.getPages()+"\n";
        data += "Language: "+super.getLanguage()+"\n";
		data += "Price: "+super.getPrice()+"\n";
        data += "Height: "+height+" cm\n";
        data += "Width: "+width+" cm\n";
        data += "Thickness: "+thickness+" cm\n";
        data += "Weight: "+weight+" gm\n";
        return data;
    }
}

