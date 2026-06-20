package files;
import java.io.*;
import java.util.*;
import entity.*;
import manager.*;

public class FileIO {

    public static void loadFromFile(Inventory inventory) {
        try {
            // Load Physical Books
            File filePhysicalBook = new File("files/PhysicalBook.txt");
            Scanner sc = new Scanner(filePhysicalBook);
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;
                String data[] = line.split(";");
                String id        = data[0];
                String name      = data[1];
                String author    = data[2];
                String edition   = data[3];
                int pages        = Integer.parseInt(data[4]);
                String language  = data[5];
                double price     = Double.parseDouble(data[6]);
                double quantity  = Double.parseDouble(data[7]);
                double height    = Double.parseDouble(data[8]);
                double width     = Double.parseDouble(data[9]);
                double thickness = Double.parseDouble(data[10]);
                double weight    = Double.parseDouble(data[11]);
                inventory.addBook(new PhysicalBook(id, name, author, edition, pages, language, price, quantity, height, width, thickness, weight));
            }
            sc.close();

            // Load Audio Books — filename was previously mismatched ("audioBook.txt" vs "AudioBook.txt"); fixed to "AudioBook.txt"
            File fileAudioBook = new File("files/AudioBook.txt");
            sc = new Scanner(fileAudioBook);
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;
                String data[]   = line.split(";");
                String id       = data[0];
                String name     = data[1];
                String author   = data[2];
                String edition  = data[3];
                int pages       = Integer.parseInt(data[4]);
                String language = data[5];
                double price    = Double.parseDouble(data[6]);
                double quantity = Double.parseDouble(data[7]);
                double duration = Double.parseDouble(data[8]);
                String type     = data[9];
                inventory.addBook(new AudioBook(id, name, author, edition, pages, language, price, quantity, duration, type));
            }
            sc.close();

        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void writeInFile(Inventory inventory) {
        try {
            FileWriter physicalBookWriter = new FileWriter(new File("files/PhysicalBook.txt"));
            FileWriter audioBookWriter    = new FileWriter(new File("files/AudioBook.txt"));

            ArrayList<Book> books = inventory.getAll();
            for (Book b : books) {
                if (b instanceof PhysicalBook) {
                    PhysicalBook pb = (PhysicalBook) b;
                    String line = pb.getId() + ";" + pb.getName() + ";" + pb.getAuthor() + ";" + pb.getEdition() + ";"
                            + pb.getPages() + ";" + pb.getLanguage() + ";" + pb.getPrice() + ";"
                            + pb.getQuantity() + ";" + pb.getHeight() + ";" + pb.getWidth() + ";"
                            + pb.getThickness() + ";" + pb.getWeight() + "\n";
                    physicalBookWriter.write(line);
                } else if (b instanceof AudioBook) {
                    AudioBook ab = (AudioBook) b;
                    String line = ab.getId() + ";" + ab.getName() + ";" + ab.getAuthor() + ";" + ab.getEdition() + ";"
                            + ab.getPages() + ";" + ab.getLanguage() + ";" + ab.getPrice() + ";"
                            + ab.getQuantity() + ";" + ab.getDuration() + ";" + ab.getType() + "\n";
                    audioBookWriter.write(line);
                }
            }
            physicalBookWriter.close();
            audioBookWriter.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}