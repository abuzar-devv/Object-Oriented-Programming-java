import java.util.Scanner;
class Device {

    String id;
    String name;
    double price;
    boolean status;
    String department;

    Device(String id, String name, double price, boolean status, String department) {

        this.id = id;
        this.name = name;
        this.price = price;
        this.status = status;
        this.department = department;

    }
}
class InventoryManagement{

    Device[] devices = new Device[5];
    Scanner input=new Scanner(System.in);

    InventoryManagement(){
        devices[0] = new Device("MED-101", "Ventilator", 50000, true, "ICU");
        devices[1] = new Device("MED-102", "ECG Machine", 25000, false, "Cardiology");
        devices[2] = new Device("MED-103", "X-Ray", 80000, true, "Radiology");
    }
    void register() {

        int x = 0;

        for (int i = 0; i < 5; i++) {
            if (devices[i] == null) {
                x++;
            }
        }

        if (x > 0) {

            int registered_devices = devices.length - x;
            System.out.println("Already registered devices: " + registered_devices);

            System.out.println("You can register maximum of " + x + " devices. Enter the no of devices you want to register in the given range:");
            int new_registration = input.nextInt();
            input.nextLine();

            if (new_registration > 0 && new_registration <= x) {

                int count = 0;

                while (count < new_registration) {

                    for (int i = 0; i < devices.length; i++) {

                        if (devices[i] == null && count < new_registration) {

                            System.out.println("Enter unique ID for equipment:");
                            String id = input.nextLine();

                            for (int j = 0; j < devices.length; j++) {

                                if (devices[j] != null && devices[j].id.equals(id)) {
                                    System.out.println("Duplicate ID. Enter again:");
                                    id = input.nextLine();
                                    j = -1; // To re run the loop to validate if there is duplication in 2nd input
                                }
                            }

                            System.out.println("Enter the name of equipment:");
                            String name = input.nextLine();

                            System.out.println("Enter the price of equipment:");
                            double price = input.nextDouble();
                            input.nextLine();

                            while (price < 0) {
                                System.out.println("Price cannot be negative. Enter again:");
                                price = input.nextDouble();
                                input.nextLine();
                            }

                            System.out.println("Enter operational status (true/false):");
                            boolean status = input.nextBoolean();
                            input.nextLine();

                            System.out.println("Enter the department:");
                            String department = input.nextLine();

                            devices[i] = new Device(id, name, price, status, department);
                            count++;
                        }
                    }
                }

            } else {
                System.out.println("Registration can be made in given range.");
            }

        } else {
            System.out.println("Registration limit cannot exceed 5 items.");
        }
    }
    void Search(){                             // Searching equipments by unique ID
        System.out.println("Input the unique ID for searching the item:");
        String id= input.next();
        boolean val=false;

        for(int i=0;i< devices.length;i++){

            if(devices[i]!=null){

                if(devices[i].id.equals(id)) {
                    System.out.println("ID:" + devices[i].id + "\nName:" + devices[i].name + "\nPrice:" + devices[i].price +
                            "\nStatus:" + devices[i].status + "\nDepartment:" + devices[i].department);
                    val=true;
                    break;
                }
            }
        }if(!val){
            System.out.println("Not found!");
        }
    }

    void UpdateStatus(){                                   //Updating the status of equipments
        System.out.println("Input the unique ID for updating its status:");
        String id= input.next();

        boolean validation=false;
        for(int i=0;i< devices.length;i++){

            if(devices[i]!=null){

                if(devices[i].id.equals(id)) {
                    System.out.println("Enter the staus (true/false):");
                    devices[i].status = input.nextBoolean();
                    System.out.println("Status updated!");
                    validation=true;
                    break;
                }
            }
        }
        if(!validation){
            System.out.println("Not found");
        }
    }

    void TotalPrice(){                                // Calculating the combined price of all equipments
        double total_price=0;

        for(int i=0;i< devices.length;i++){

            if(devices[i]!=null) {
                total_price += devices[i].price;
            }
        }

        System.out.println("Total price of all equipments is :"+total_price);

    }

    void TotalOperationalDevices(){                      // Counting total no of operational equipments
        int count=0;

        for(int i=0;i< devices.length;i++){

            if(devices[i]!=null){
                if(devices[i].status==true) {
                    count++;
                }
            }
        }
        System.out.println("Total no of operational devices:"+count);
    }

    void DisplayInventory(){
        for (int i=0;i< devices.length;i++){

            if(devices[i]!=null) {
                System.out.println("-----------------------------------------------------");
                System.out.println("ID:" + devices[i].id + "\nName:" + devices[i].name + "\nPrice:" + devices[i].price + "\nStatus:" + devices[i].status +
                        "\nDepartment:" + devices[i].department);
            }
        }

    }
}

class Main1{

    public static void main(String[] args) {
        InventoryManagement Test=new InventoryManagement();
        Test.UpdateStatus();
    }
}

