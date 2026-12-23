package MethodOverridingPractice;

public class ExpressDelivery extends FoodDelivery{

    ExpressDelivery(String delivery_id, String customer_name, String address, double distance){
        super(delivery_id, customer_name, address, distance);
    }

    @Override
    double CalculateDeliveryCharges(){

        double total=super.CalculateDeliveryCharges()+200;
        return total;
    }

    @Override
    void DisplayInformation(){
        System.out.println("This is Express delivery , it costs 200 PKR extra");
        super.DisplayInformation();
    }
}
