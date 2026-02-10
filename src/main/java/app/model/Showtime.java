package app.model;

import java.sql.Timestamp;

public class Showtime {
    private int id;
    private int movieId;
    private Timestamp startTime;
    private int hallNumber;

    public int getId(){return id;}
    public void setId(int id){this.id=id;}
    public int getMovieId(){return movieId;}
    public void setMovieId(int movieId){this.movieId=movieId;}
    public Timestamp getStartTime(){return startTime;}
    public void setStartTime(Timestamp t){this.startTime=t;}
    public int getHallNumber(){return hallNumber;}
    public void setHallNumber(int h){this.hallNumber=h;}
}
