package entity;

public class  AudioBook extends Book {
    private double duration;
    private String type;

    public AudioBook() {
        super();
    }
    public AudioBook(String id, String name, String author, String Edition, int pages, String language, double price, double duration, String type) {
        super(id, name, author, Edition, pages, language, price);
        setDuration(duration);
        setType(type);
    }
    public AudioBook(String id, String name, String author, String Edition, int pages, String language, double price,double quantity, double duration, String type) {
        super(id, name, author, Edition, pages, language, price, quantity);
        setDuration(duration);
        setType(type);
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public double getDuration() {
        return duration;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public void displayDetails() {
        System.out.println("Id: " + super.getId());
        System.out.println("Name: " + super.getName());
        System.out.println("Author: " + super.getAuthor());
        System.out.println("Edition: " + super.getEdition());
        System.out.println("Pages: " + super.getPages());
        System.out.println("Language: " + super.getLanguage());
        System.out.println("Price: " + super.getPrice());
        System.out.println("Duration: " + duration+" hours");
        System.out.println("Type: " + type);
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
        data += "Duration: "+duration+" hours\n";
        data += "Type: "+type+"\n";
        return data;
    }
}
