package assignment3;

import java.util.Set;

public class Tweeter {
    private String subject;
    private int year;
    private int views;
    private Set<String> hashtag;

    public Tweeter(String subject, int year, int views, Set<String> hashtag) {
        this.subject = subject;
        this.year = year;
        this.views = views;
        this.hashtag = hashtag;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }

    public Set<String> getHashtag() {
        return hashtag;
    }

    public void setHashtag(Set<String> hashtag) {
        this.hashtag = hashtag;
    }

    @Override
    public String toString() {
        return "Tweeter [subject=" + subject + ", year=" + year + ", views=" + views + ", hashtag=" + hashtag + "]";
    }

}
