package app.model;

import java.sql.Timestamp;

public class Booking {
    private int id;
    private String customerName;
    private Timestamp createdAt;

    public int getId(){return id;}
    public void setId(int id){this.id=id;}
    public String getCustomerName(){return customerName;}
    public void setCustomerName(String n){this.customerName=n;}
    public Timestamp getCreatedAt(){return createdAt;}
    public void setCreatedAt(Timestamp t){this.createdAt=t;}
}
