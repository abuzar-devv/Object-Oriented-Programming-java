package MethodOverridingPractice;

public class FoodDelivery {

    private String delivery_id;
    private String customer_name;
    private String address;
    private double distance;

    FoodDelivery(String delivery_id, String customer_name, String address, double distance) {

        if (delivery_id == null || delivery_id.isBlank()) {
            throw new IllegalArgumentException("Delivery id can't be empty");
        }

        if (customer_name == null || customer_name.isBlank()) {
            throw new IllegalArgumentException("Name can't be empty");
        }

        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Address can't be empty");
        }

        if (distance < 0) {
            throw new IllegalArgumentException("Distance can't be less than 0");
        }

        this.delivery_id = delivery_id;
        this.customer_name = customer_name;
        this.address = address;
        this.distance=distance;
    }

    double getDistance(){
        return distance;
    }

    String getDelivery_id(){
        return delivery_id;
    }

    String getCustomer_name(){
        return customer_name;
    }

    String getAddress(){
        return address;
    }

    double CalculateDeliveryCharges(){
        if(distance>0 && distance<1){
            return distance*1.50;
        }else {
            return distance*2;
        }
    }

    void DisplayInformation(){
        System.out.println("Delivery ID:"+delivery_id+"\nCustomer Name:"+customer_name
        +"\nAddress:"+address+"\nDistance:"+distance+"\nDelivery Charges:"+CalculateDeliveryCharges());
    }
}

