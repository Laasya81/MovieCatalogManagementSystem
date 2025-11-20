package MovieCatalog;

import javax.swing.*;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class MovieApp {
    public static void main(String[] args) {
        List<Movie> movieList = Arrays.asList(
                new Movie("Inception", "Action", "Christopher Nolan", 2010, 8.8, 148),
                new Movie("The Dark Knight", "Action", "Christopher Nolan", 2008, 9.0, 152),
                new Movie("Interstellar", "Sci-Fi", "Christopher Nolan", 2014, 8.6, 169),
                new Movie("Titanic", "Romance", "James Cameron", 1997, 7.8, 195),
                new Movie("The Matrix", "Action", "Wachowski", 1999, 8.7, 136),
                new Movie("Jurassic Park", "Adventure", "Steven Spielberg", 1993, 8.1, 127),
                new Movie("E.T.", "Sci-Fi", "Steven Spielberg", 1982, 7.9, 115),
                new Movie("Saving Private Ryan", "War", "Steven Spielberg", 1998, 8.6, 169),
                new Movie("The Godfather", "Crime", "Francis Ford Coppola", 1972, 9.2, 175),
                new Movie("The Matrix", "Action", "Lana Wachowski", 1999, 8.7, 136),
                new Movie("Forrest Gump", "Comedy", "Robert Zemeckis", 1994, 8.8, 142),
                new Movie("The Notebook", "Romance", "Nick Cassavetes", 2004, 7.8, 123),
                new Movie("Get Out", "Horror", "Jordan Peele", 2017, 7.7, 104),
                new Movie("The Shawshank Redemption", "Drama", "Frank Darabont", 1994, 9.3, 142),
                new Movie("Pulp Fiction", "Crime", "Quentin Tarantino", 1994, 8.9, 154)
        );

        MovieService service = new MovieService(movieList);

        System.out.println("\n===== BASIC TASKS =====");
        service.findReleasedAfter(2000).forEach(System.out::println);
        service.getActionMovieTitles().forEach(System.out::println);
        service.findByDirector("Christopher Nolan").forEach(System.out::println);
        service.findByRatingAbove(8.0).forEach(System.out::println);
        service.findShortMovies(120).forEach(System.out::println);
        service.findTitlesStartingWith("The").forEach(System.out::println);
        service.getDistinctDirectors().forEach(System.out::println);
        service.findByGenres("Action").forEach(System.out::println);
        service.findByReleaseRange(1995,2000).forEach(System.out::println);
        service.findByRatingBetween(7.8,7.9).forEach(System.out::println);
        // ---------------- INTERMEDIATE TASKS ----------------
        System.out.println("\n===== INTERMEDIATE TASKS =====");
        service.sortByYearAsc().forEach(System.out::println);
        service.sortByRatingDesc().forEach(System.out::println);
        service.topRatedMovies(200).size();
        service.latestMovies(2025).forEach(System.out::println);
        service.sortByTitle().forEach(System.out::println);
        service.shortestMovies(115).forEach(System.out::println);
        service.sortByGenreThenRating().forEach(System.out::println);
        System.out.println("Average Rating: " + service.averageRating());
        System.out.println("Longest Movie Duration: " + service.longestMovieDuration());
        System.out.println("Total Movies Count: " + service.totalMovies());
        // ---------------- ADVANCED TASKS ----------------
        System.out.println("\n===== ADVANCED TASKS =====");
        service.countMoviesPerGenre().forEach((g,c) -> System.out.println(g + " : " + c));
        service.highestRatedMoviePerGenre().get(Map.ofEntries());
        service.lowestRatedBySpielberg().orElse(null);
        System.out.println(service.sumOfActionDurations());
        System.out.println(service.oldestMovie());
        System.out.println(service.newestMovie());
        System.out.println(service.groupByGenre());
        System.out.println(service.groupByDirector());
        System.out.println(service.partitionByRating());
        System.out.println(service.groupByDecade());
        System.out.println(service.countMoviesPerDirector());
        System.out.println(service.averageRatingPerGenre());
        System.out.println(service.longestMoviePerGenre());
        System.out.println(service.partitionByShortLong());
        System.out.println(service.allMoviesAbove5());
        System.out.println(service.anyTarantinoMovie());
        System.out.println(service.firstMovieAfter2010());
        System.out.println(service.lastMovieByReleaseYear());
        System.out.println(service.findDuplicateTitles());
        System.out.println(service.titlesInUppercase());
        System.out.println(service.concatenateTitles());
        System.out.println(service.highestRating());
        System.out.println(service.countTitleKeyword("The"));
        System.out.println(service.directorsWithMoreThan3Movies());
        System.out.println(service.averageHorrorDuration());
        System.out.println(service.distinctGenres());
        System.out.println(service.top3MoviesPerGenre());
        System.out.println(service.ratingAboveAverage());
        System.out.println(service.releasedInLeapYears());
        System.out.println(service.palindromicTitles());
        System.out.println("\n===== ABSTRACT REPORT =====");
        AbstractMovieReport.Examle e= new AbstractMovieReport.Examle();
        e.see();
        e.review();
        e.rating();
    }
}
