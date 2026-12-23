package MethodOverridingPractice;

public class SameDayDelivery extends FoodDelivery{

    SameDayDelivery(String delivery_id, String customer_name, String address, double distance){
        super(delivery_id, customer_name, address, distance);
    }

    @Override
    double CalculateDeliveryCharges(){

        double total=super.CalculateDeliveryCharges()+100;
        return total;
    }

    @Override
    void DisplayInformation(){
        System.out.println("This is same day delivery , it costs 100 PKR extra");
        super.DisplayInformation();
    }
}
