package Employee_inheritance;

public class AdministrativeAssistant extends Employees{

    public String department;

    AdministrativeAssistant(String name,String employee_id, double salary , String department){

        super(name,employee_id,salary);
        this.department=department;

    }

    void DisplayInformation(){

        DisplayInformationAll();
        System.out.println("Department:"+department);

    }
}

