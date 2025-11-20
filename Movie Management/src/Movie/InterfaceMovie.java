package Movie;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public interface InterfaceMovie {
        List<Movie> moviesReleasedAfter(int year);

        List<String> titlesByGenre(String genre);

        List<Movie> moviesByDirector(String director);

        List<Movie> moviesWithRatingHigherThan(double rating);

        List<Movie> moviesShorterThan(int minutes);

        List<Movie> moviesTitleStartsWith(String prefix);

        Set<String> distinctDirectors();

        List<Movie> moviesByAnyGenre(Set<String> genres);

        List<Movie> moviesReleasedInDecade(int decadeStart);

        List<Movie> moviesWithRatingBetween(double low, double high);

        List<Movie> sortByReleaseYearAsc();

        List<Movie> sortByRatingDesc();

        List<Movie> topNByRating(int n);

        List<Movie> latestNMovies(int n);

        List<Movie> sortByTitle();

        List<Movie> shortestNMovies(int n);

        Map<String, List<Movie>> groupByGenreThenSortByRating();

        double averageRating();

        long totalMoviesCount();

        Map<String, Long> countByGenre();

        Map<String, Optional<Movie>> highestRatedMovieByGenre();

        Optional<Movie> lowestRatedMovieByDirector(String director);

        int totalDurationByGenre(String genre);

        Optional<Movie> oldestMovie();

        Optional<Movie> newestMovie();

        Map<String, List<Movie>> groupByGenre();

        Map<String, List<Movie>> groupByDirector();

        Map<Boolean, List<Movie>> partitionByRating(double pivot);

        Map<String, List<Movie>> groupByReleaseDecade();

        Map<String, Long> moviesPerDirectorCount();

        Map<String, Double> averageRatingPerGenre();

        Map<String, Optional<Movie>> longestMoviePerGenre();

        Map<Boolean, List<Movie>> partitionByDuration(int pivotMinutes);

        boolean allMoviesAboveRating(double rating);

        boolean anyMovieByDirector(String director);

        Optional<Movie> firstMovieReleasedAfter(int year);

        Optional<Movie> lastMovieByReleaseYear();

        Set<String> duplicateTitles();

        List<String> allTitlesUppercase();

        String joinAllTitles();

        Optional<Movie> highestRatedUsingReduce();

        long countTitlesContaining(String keyword);

        Set<String> directorsWithMoreThanNMovies(long n);

        double averageDurationByGenre(String genre);

        Set<String> allGenresDistinct();

        Map<String, List<Movie>> topNPerGenreByRating(int n);

        List<Movie> moviesAboveAverageRating();

        List<Movie> moviesReleasedInLeapYears();

        List<Movie> palindromicTitles();
    }
