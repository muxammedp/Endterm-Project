package app.patterns;

import app.model.Movie;

public class MovieFactory {
    public static Movie create(String t,int d,String g,String dir){
        Movie m=new Movie();
        m.setTitle(t);
        m.setDurationMinutes(d);
        m.setGenre(g);
        m.setDirector(dir);
        return m;
    }
}
