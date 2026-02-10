package app.model;

public class Seat {
    private int id;
    private int hallNumber;
    private int seatRow;
    private int seatNumber;

    public int getId(){return id;}
    public void setId(int id){this.id=id;}
    public int getHallNumber(){return hallNumber;}
    public void setHallNumber(int h){this.hallNumber=h;}
    public int getSeatRow(){return seatRow;}
    public void setSeatRow(int r){this.seatRow=r;}
    public int getSeatNumber(){return seatNumber;}
    public void setSeatNumber(int n){this.seatNumber=n;}
}
