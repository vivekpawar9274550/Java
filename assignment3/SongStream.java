package assignment3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class SongStream {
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

    public static void main(String[] args) {
        List<Song> songlist = initializeData();
        System.out.println("----------------Initial list----------------");
        Stream<Song> stream = songlist.stream();
        stream.forEach(System.out::println);

        stream = songlist.stream();
        System.out.println("-----------Songs from Current year -----------");
        Stream<Song> byYear = stream.filter((song) ->song.getYear() == 2026);
        byYear.forEach(System.out::println);

        System.out.println("-----------Songs from Artist - KK -----------");
        stream = songlist.stream();
        Stream<Song> byArtist = stream.filter((song) -> song.getArtists().contains("KK"));
        byArtist.forEach(System.out::println);

        System.out.println("------------Filter songs by Rating---------------");
        stream = songlist.stream();
        Predicate<Song> byRating = (song) -> song.getRating() >= 4.5f;
        stream.filter(byRating).forEach(System.out::println);

        System.out.println("----------Top 2 trending songs------------");
        stream = songlist.stream();
        Comparator<Song> byTrending = Comparator.comparing((song) -> song.getRating());
        stream.sorted(byTrending.reversed()).limit(2).forEach(System.out::println);

        // OR
        // Comparator<Song> byTrending = Comparator.comparing((Song song) -> song.getRating()).reversed();
        // stream.sorted(byTrending).limit(2).forEach(System.out::println);

    }
}
