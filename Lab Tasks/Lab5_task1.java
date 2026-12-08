
import java.util.Date;

// Parent class
class Person {
    String name;
    String address;
    String phoneNumber;
    String emailAddress;

    Person(String name, String address, String phoneNumber, String emailAddress) {
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
    }
}

// Student inherits Person
class Student extends Person {
    String status;

    Student(String name, String address, String phoneNumber,
            String emailAddress, String status) {

        super(name, address, phoneNumber, emailAddress);
        this.status = status;
    }
}

// Employee inherits Person
class Employee extends Person {
    String office;
    double salary;
    Date dateHired;

    Employee(String name, String address, String phoneNumber,
             String emailAddress, String office, double salary, Date dateHired) {

        super(name, address, phoneNumber, emailAddress);

        this.office = office;
        this.salary = salary;
        this.dateHired = dateHired;
    }
}

// Faculty inherits Employee
class Faculty extends Employee {
    String officeHours;
    String rank;

    Faculty(String name, String address, String phoneNumber,
            String emailAddress, String office, double salary,
            Date dateHired, String officeHours, String rank) {

        super(name, address, phoneNumber, emailAddress,
                office, salary, dateHired);

        this.officeHours = officeHours;
        this.rank = rank;
    }
}

// Staff inherits Employee
class Staff extends Employee {
    String title;

    Staff(String name, String address, String phoneNumber,
          String emailAddress, String office, double salary,
          Date dateHired, String title) {

        super(name, address, phoneNumber, emailAddress,
                office, salary, dateHired);

        this.title = title;
    }
}

// Main class
class main {
    public static void main(String[] args) {

        Student s = new Student(
                "Ali", "Lahore", "03001234567",
                "ali@gmail.com", "Freshman"
        );

        Faculty f = new Faculty(
                "Ahmed", "Lahore", "03001112233",
                "ahmed@gmail.com", "Room 101", 80000,
                new Date(), "9 AM - 2 PM", "Professor"
        );

        Staff st = new Staff(
                "Usman", "Lahore", "03004445566",
                "usman@gmail.com", "Room 202", 50000,
                new Date(), "Lab Assistant"
        );

        System.out.println("Student: " + s.name);
        System.out.println("Student Status: " + s.status);

        System.out.println("\nFaculty: " + f.name);
        System.out.println("Faculty Rank: " + f.rank);

        System.out.println("\nStaff: " + st.name);
        System.out.println("Staff Title: " + st.title);
    }
}
