
import java.util.Scanner;

// Parent class
class Publication {
    String title;
    double price;

    void set(String title, double price) {
        this.title = title;
        this.price = price;
    }

    void get() {
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
    }

    void display() {
        get();
    }
}

// Book class
class Book extends Publication {
    int pageCount;

    void set(String title, double price, int pageCount) {
        super.set(title, price);
        this.pageCount = pageCount;
    }

    void display() {
        super.display();
        System.out.println("Pages: " + pageCount);
    }
}

// Tape class
class Tape extends Publication {
    double playingTime;

    void set(String title, double price, double playingTime) {
        super.set(title, price);
        this.playingTime = playingTime;
    }

    void display() {
        super.display();
        System.out.println("Playing Time: " + playingTime + " minutes");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Book b = new Book();

        System.out.println("Enter Book Title:");
        String title = input.nextLine();

        System.out.println("Enter Book Price:");
        double price = input.nextDouble();

        System.out.println("Enter Page Count:");
        int pages = input.nextInt();

        b.set(title, price, pages);

        input.nextLine();

        Tape t = new Tape();

        System.out.println("\nEnter Tape Title:");
        title = input.nextLine();

        System.out.println("Enter Tape Price:");
        price = input.nextDouble();

        System.out.println("Enter Playing Time (minutes):");
        double time = input.nextDouble();

        t.set(title, price, time);

        System.out.println("\n--- Book Details ---");
        b.display();

        System.out.println("\n--- Tape Details ---");
        t.display();

        input.close();
    }
}
