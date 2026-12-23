package Employee_inheritance;

public class Employees {

    private String employee_id;
    private String name;
    private double salary;

    Employees(String name,String employee_id,double salary){
        this.name=name;
        this.employee_id=employee_id;
        this.salary=salary;
    }

    void DisplayInformationAll(){

        System.out.println("Name:"+name+"\nEmployee ID:"+employee_id+
                "\nSalary:"+salary);

    }

    String getEmployee_id(){
        return employee_id;
    }

    void setEmployee_id(String employee_id){

        if(employee_id!=null && !employee_id.isBlank()){

            this.employee_id=employee_id;
        }else {
            System.out.println("Invalid ID");
        }
    }

    String getName(){
        return name;
    }

    void setName(String name){

        if(name!=null && !name.isBlank()){
            this.name=employee_id;

        }else {
            System.out.println("Invalid ID");
        }
    }

    double getSalary(){
        return salary;
    }

    void setSalary(double salary){

        if(salary>0){
            this.salary=salary;

        }else {
            System.out.println("Salary can't be -ve");
        }
    }
}
