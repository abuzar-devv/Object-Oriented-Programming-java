import java.util.Scanner;

class Equipments {

    String equipment_name;
    String id;
    String lab_name;
    double purchase_price;
    Boolean operational_status;

    Equipments[] data = new Equipments[5];
    Scanner input = new Scanner(System.in);

    Equipments(){
        // Constructor overloading to declare object to call method in main class
    }

    Equipments(String equipment_name, String id, String lab_name, double purchase_price, boolean operational_status) {

        this.equipment_name = equipment_name;
        this.id = id;
        this.lab_name = lab_name;
        this.purchase_price = purchase_price;
        this.operational_status = operational_status;
    }

    void DataEntry() {

        for (int i = 0; i < data.length; i++) {
            System.out.println("Enter equipment name:");
            equipment_name = input.nextLine();

            System.out.println("Enter equipment's unique id:");
            id = input.nextLine();

            for (int j = 0; j < i; j++) {

                while (data[j].id.equals(id)) {
                    System.out.println("Re-enter ID:");
                    id = input.nextLine();
                }

            }

            System.out.println("Enter lab name:");
            lab_name = input.nextLine();

            System.out.println("Enter purchase price:");
            purchase_price = input.nextDouble();
            input.nextLine();

            while (purchase_price < 0) {
                System.out.println("Purchase price can't be -ve , re-enter the price:");
                purchase_price = input.nextDouble();
                input.nextLine();
            }

            System.out.println("Enter operational status:");
            operational_status = input.nextBoolean();
            input.nextLine();

            // Creating object here
            data[i] = new Equipments(equipment_name, id, lab_name, purchase_price, operational_status);
        }


    }

    void display(){
        for(int i=0;i<data.length;i++){

            System.out.println("---------------------------------");
            System.out.println("Equipment name:"+data[i].equipment_name);
            System.out.println("ID:"+data[i].id);
            System.out.println("Lab name:"+data[i].lab_name);
            System.out.println("Purchase price:"+data[i].purchase_price);
            System.out.println("Operational status:"+data[i].operational_status);

        }
    }
}

class Main{
    public static void main(String[] args) {

        Equipments Equipment_manager=new Equipments();

        Equipment_manager.DataEntry();
        Equipment_manager.display();
    }
}


