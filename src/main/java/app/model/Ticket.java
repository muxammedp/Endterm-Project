package app.model;

import java.math.BigDecimal;

public class Ticket {
    private int id;
    private int bookingId;
    private int showtimeId;
    private int seatId;
    private BigDecimal price;

    public int getId(){return id;}
    public void setId(int id){this.id=id;}
    public int getBookingId(){return bookingId;}
    public void setBookingId(int b){this.bookingId=b;}
    public int getShowtimeId(){return showtimeId;}
    public void setShowtimeId(int s){this.showtimeId=s;}
    public int getSeatId(){return seatId;}
    public void setSeatId(int s){this.seatId=s;}
    public BigDecimal getPrice(){return price;}
    public void setPrice(BigDecimal p){this.price=p;}
}
