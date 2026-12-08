
class Computer {
    int wordsize;
    int memorysize;
    int storagesize;
    int speed;

    // Default constructor
    Computer() {
    }

    // Parameterized constructor
    Computer(int wordsize, int memorysize, int storagesize, int speed) {
        this.wordsize = wordsize;
        this.memorysize = memorysize;
        this.storagesize = storagesize;
        this.speed = speed;
    }

    // Display function
    void display() {
        System.out.println("Word Size: " + wordsize + " bits");
        System.out.println("Memory Size: " + memorysize + " MB");
        System.out.println("Storage Size: " + storagesize + " MB");
        System.out.println("Speed: " + speed + " MHz");
    }
}

class Laptop extends Computer {
    double length;
    double width;
    double height;
    double weight;

    // Default constructor
    Laptop() {
    }

    // Parameterized constructor
    Laptop(int wordsize, int memorysize, int storagesize, int speed,
           double length, double width, double height, double weight) {

        super(wordsize, memorysize, storagesize, speed);

        this.length = length;
        this.width = width;
        this.height = height;
        this.weight = weight;
    }

    // Display function
    void display() {
        super.display();

        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
        System.out.println("Weight: " + weight);
    }
}

public class Main {
    public static void main(String[] args) {

        Laptop l = new Laptop(64, 8192, 512000, 3000,
                              35, 25, 2, 1.5);

        l.display();
    }
}
