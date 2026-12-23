package Employee_inheritance;

public class Main {
    public static void main(String[] args) {

        TeachingAssistants TA=new TeachingAssistants("Abu Zar","A1",-220000,"CS");
        AdministrativeAssistant AA=new AdministrativeAssistant("Ibrahim","A2",200000,"Phyics");

        TA.DisplayInformation();
        System.out.println("-------------------");
        AA.DisplayInformation();
    }
}
