package app.patterns;

import app.model.Booking;

public class BookingBuilder {
    private String customerName;

    public BookingBuilder customerName(String n){
        this.customerName=n;
        return this;
    }

    public Booking build(){
        Booking b=new Booking();
        b.setCustomerName(customerName);
        return b;
    }
}
