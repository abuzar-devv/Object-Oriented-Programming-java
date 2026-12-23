package MethodOverridingPractice;

public class Main{

    public static void main(String[] args) {

        try {

            StandardDelivery d1=new StandardDelivery("A1","Ali","Bahria town",2.2);
            SameDayDelivery d2=new SameDayDelivery("A2","Abu zar","Agrics Town",3.1);
            ExpressDelivery d3=new ExpressDelivery("A3","Sara","Karachi",0.5);

            d2.CalculateDeliveryCharges();
            System.out.println("---------");
            d2.DisplayInformation();

        } catch (Exception e) {
            System.out.println("Something went wrong: " + e.getMessage());
        }

    }
}
