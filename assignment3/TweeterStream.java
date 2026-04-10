package assignment3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class TweeterStream {
    public static List<Tweeter> initializeData() {
        List<Tweeter> tweeters = new ArrayList<Tweeter>();
        tweeters.add(new Tweeter("Pune", 2025, 11000, Set.of("#punerains", "#flood")));
        tweeters.add(new Tweeter("Flood", 2025, 8000, Set.of("#punerains", "#flood", "#weatherupdate")));
        tweeters.add(new Tweeter("Rain", 2024, 5000, Set.of("#punerains", "#flood")));
        tweeters.add(new Tweeter("Pune", 2024, 15000, Set.of("#punerains", "#flood", "#weatherupdate")));
        tweeters.add(new Tweeter("Pune", 2025, 13000, Set.of("#punerains", "#flood")));
        tweeters.add(new Tweeter("Flood", 2026, 7000, Set.of("#punerains", "#flood", "#weatherupdate")));
        tweeters.add(new Tweeter("Rain", 2026, 3000, Set.of("#punerains", "#flood")));
        tweeters.add(new Tweeter("Pune", 2026, 17000, Set.of("#punerains", "#flood", "#weatherupdate")));
        return tweeters;
    }

    public static void main(String[] args) {
        List<Tweeter> lst = initializeData();
        Stream<Tweeter> stream = lst.stream();
        System.out.println("-----------Tweets from Current year -----------");
        Stream<Tweeter> byYear = stream.filter((twt) ->twt.getYear() == 2025);
        byYear.forEach(System.out::println);

        System.out.println("-----------Tweets from hashtag #flood -----------");
        stream = lst.stream();
        Stream<Tweeter> byhashtag = stream.filter((twt) ->twt.getHashtag().contains("#weatherupdate"));
        byhashtag.forEach(System.out::println);

        System.out.println("-----------Count tweets by subject-----------");
        stream = lst.stream();
        Map<String,Long> countBySubject = stream.collect(Collectors.groupingBy(Tweeter::getSubject, Collectors.counting()));
        countBySubject.forEach((k, v) -> System.out.println(k + ": " + v));

        System.out.println("------------Filter by views---------------");
        stream = lst.stream();
        Predicate<Tweeter> byViews = (twt) -> twt.getViews() > 10000;
        stream.filter(byViews).forEach(System.out::println);
        
        System.out.println("----------Top 5 trending tweets------------");
        stream = lst.stream();
        // Comparator<Tweeter> byTrending = Comparator.comparing(Tweeter::getViews).reversed();
        Comparator<Tweeter> byTrending = Comparator.comparing((twt) -> twt.getViews());
        stream.sorted(byTrending.reversed()).limit(5).forEach(System.out::println);

    }

}
