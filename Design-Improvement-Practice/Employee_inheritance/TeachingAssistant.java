package Employee_inheritance;


class TeachingAssistants extends Employees{

    private String subject;

    TeachingAssistants(String name,String employee_id, double salary , String subject){

        super(name,employee_id,salary);
        this.subject=subject;

    }

    void DisplayInformation(){

        DisplayInformationAll();
        System.out.println("Subject:"+subject);

    }

}
