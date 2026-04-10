package assignment2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class SongCollection {
    public static List<Song> initializeData() {
        List<Song> songs = new ArrayList<Song>();
        songs.add(new Song(1, "dddd", Set.of("DS","AS"), 2026, 4.5f));
        songs.add(new Song(2, "bbbb", Set.of("King","Kong"), 2025, 4.1f));
        songs.add(new Song(4, "cccc", Set.of("Honey","Badshah"), 2024, 4.2f));
        songs.add(new Song(3, "aaaa", Set.of("KK","Sonu"), 2023, 4.3f));
        songs.add(new Song(6, "ffff", Set.of("ffff","gggg"), 2026, 4.5f));
        songs.add(new Song(8, "abcd", Set.of("aabb","KK"), 2026, 4.7f));
        return songs;
    }

    public static void printList(List<Song> songlist) {
        for (Song s : songlist) {
            System.out.println(s);
        }
    }
    
    public static void addSong(List<Song> songlist, Song song){
        Boolean exists = false;
        for (Song s : songlist) {
            if (s.getSerialNo() == song.getSerialNo()) {
                exists = true;
                System.out.println("Duplicate Song serial Number");
                break;
            }
        }
        if (!exists) {
            songlist.add(song);
        }
    }

    public static void removeSong(List<Song> songlist, Song song){
        Iterator<Song> it = songlist.iterator();
        boolean exists = false;
        while (it.hasNext()) {
            Song s = it.next();
            if(s.getSerialNo() == song.getSerialNo()){
                exists = true;
                it.remove();
                break;
            }
        }
        if(!exists){
            System.out.println("Song Not found");
        }
    }

    public static List<Song> updateSong(List<Song> songlist, Song song, float newRating){
        List<Song> updatedSong = new ArrayList<Song>();
        Iterator<Song> it = songlist.iterator();
        while (it.hasNext()) {
            Song s = it.next();
            if(s.getSerialNo() == song.getSerialNo()){
                s.setRating(newRating);
            }
        }
        return updatedSong;
    }

    public static List<Song> filterByTitle(List<Song> songlist, String title){
        List<Song> filtered = new ArrayList<Song>();
        for(Song s : songlist){
            if(s.getTitle().contains(title)){
                filtered.add(s);
            }
        }
        return filtered;
    }

    public static List<Song> filterByYear(List<Song> songlist, int year){
        List<Song> filtered = new ArrayList<Song>();
        for(Song s : songlist){
            if(s.getYear() == year){
                filtered.add(s);
            }
        }
        return filtered;
    }

    public static List<Song> filterByArtist(List<Song> songlist, String artist){
        List<Song> filtered = new ArrayList<Song>();
        for(Song s : songlist){
            if(s.getArtists().contains(artist)){
                filtered.add(s);
            }
        }
        return filtered;
    }

    public static Map<String, Integer> getTitlemap(List<Song> songlist){
        Map<String, Integer> titleMap = new TreeMap<String, Integer>();
        for(Song s: songlist){
            titleMap.put(s.getTitle(), s.getYear());
        }
        return titleMap;
    }

    
    public static void main(String[] args) {
        List<Song> songlist = initializeData();
        System.out.println("----------------Initial list----------------");
        printList(songlist);

        System.out.println("\n----------------Adding Song-------------");
        addSong(songlist, new Song(5, "eeee", Set.of("KishorDa", "LataJi"), 1970, 4.8f));
        printList(songlist);

        System.out.println("\n---------------Removing Song------------");
        removeSong(songlist, new Song(2, "bbbb", Set.of("King", "Kong"), 2025, 4.1f));
        printList(songlist);

        System.out.println("\n---------------Updating song------------");
        updateSong(songlist, new Song(3, "aaaa", Set.of("KK","Sonu"), 2023, 4.3f), 4.8f);
        printList(songlist);
        
        System.out.println("\n---------------Sort by Title----------------");
        Collections.sort(songlist, new TitleComparator());
        printList(songlist);

        System.out.println("\n---------------Search by title-------------");
        List<Song> byTitle = filterByTitle(songlist, "aaaa");
        printList(byTitle);

        System.out.println("\n---------------Search by year-------------");
        List<Song> byYear = filterByYear(songlist, 2026);
        printList(byYear);

        System.out.println("\n---------------Search by artist-------------");
        List<Song> byartist = filterByArtist(songlist, "KK");
        printList(byartist);

        System.out.println("\n--------------Map Title and year----------");
        Map<String,Integer> titleMap = getTitlemap(songlist);
        System.out.println(titleMap);

        System.out.println("\n----------Song with Min rating---------");
        Song minRate = Collections.min(songlist, new RatingComparator());
        System.out.println( minRate);

        System.out.println("\n----------Song with Max rating----------" );
        Song maxRate = Collections.max(songlist,new RatingComparator());
        System.out.println(maxRate);
    }
}