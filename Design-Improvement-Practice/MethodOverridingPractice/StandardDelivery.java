package MethodOverridingPractice;

public class StandardDelivery extends FoodDelivery {

    StandardDelivery(String delivery_id, String customer_name, String address, double distance){
        super(delivery_id, customer_name, address, distance);
    }

    @Override
    void DisplayInformation(){
        System.out.println("It is standard delivery");
        super.DisplayInformation();
    }
}
