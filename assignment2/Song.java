package assignment2;

import java.util.Set;

public class Song implements Comparable<Song>{
    private int serialNo;
    private String title;
    private Set<String> artists;
    private int year;
    private float rating;
    public Song(int serialNo, String title, Set<String> artists, int year, float rating) {
        this.serialNo = serialNo;
        this.title = title;
        this.artists = artists;
        this.year = year;
        this.rating = rating;
    }
    public int getSerialNo() {
        return serialNo;
    }
    public void setSerialNo(int serialNo) {
        this.serialNo = serialNo;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public Set<String> getArtists() {
        return artists;
    }
    public void setArtists(Set<String> artists) {
        this.artists = artists;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public float getRating() {
        return rating;
    }
    public void setRating(float rating) {
        this.rating = rating;
    }
    @Override
    public String toString() {
        return "Song [serialNo=" + serialNo + ", title=" + title + ", artists=" + artists + ", year=" + year
                + ", rating=" + rating + "]";
    }
    @Override
    public int compareTo(Song o) {
        return this.serialNo - o.serialNo;
    }

    
}
