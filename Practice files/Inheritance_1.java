
class Staff {

    protected String designation;
    protected String id;
    protected String name;
    protected int joining_year;
    protected double salary;

    void display() {
        System.out.println("-------------------------------------------");
        System.out.println("ID:" + id +
                "\nDesignation:" + designation +
                "\nName:" + name +
                "\nJoining year:" + joining_year +
                "\nSalary:" + salary);
    }
}

class Doctor extends Staff {

    private String specialization;
    private double consultion_fee;

    Doctor(String designation, String id, String name, int joining_year,
           double salary, String specialization, double consultion_fee) {

        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }

        if (consultion_fee < 0) {
            throw new IllegalArgumentException("Consultion fee cannot be negative");
        }

        this.designation = designation;
        this.id = id;
        this.name = name;
        this.joining_year = joining_year;
        this.salary = salary;
        this.specialization = specialization;
        this.consultion_fee = consultion_fee;
    }
}

class Nurses extends Staff {

    Nurses(String designation, String id, String name, int joining_year, double salary) {

        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }

        this.designation = designation;
        this.id = id;
        this.name = name;
        this.joining_year = joining_year;
        this.salary = salary;
    }
}

class Clerk extends Staff {

    Clerk(String designation, String id, String name, int joining_year, double salary) {

        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }

        this.designation = designation;
        this.id = id;
        this.name = name;
        this.joining_year = joining_year;
        this.salary = salary;
    }
}

class Main {
    public static void main(String[] args) {

        Doctor emp1 = new Doctor("Doctor", "E-1", "Abuzar", 2020, 450000, "Surgeon", 12000);

        Nurses emp2 = new Nurses("Nurse", "E-2", "Ali", 2021, 65000);

        Clerk emp3 = new Clerk("Clerk", "E-3", "Ahmed", 2022, 45000);

        emp1.display();
        emp2.display();
        emp3.display();
    }
}
