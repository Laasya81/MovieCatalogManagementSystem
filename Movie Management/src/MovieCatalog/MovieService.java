package MovieCatalog;

import java.util.*;
import java.util.stream.Collectors;

public class MovieService {
    private List<Movie> movies;

    public MovieService(List<Movie> movies) {
        this.movies = movies;
    }

    // ===== Basic Operations =====
    public List<Movie> findReleasedAfter(int year) {
        return movies.stream()
                .filter(m -> m.getReleaseYear() > year)
                .collect(Collectors.toList());
    }

    public List<String> getActionMovieTitles() {
        return movies.stream()
                .filter(m -> "Action".equalsIgnoreCase(m.getGenre()))
                .map(Movie::getTitle)
                .collect(Collectors.toList());
    }

    public List<Movie> findByDirector(String director) {
        return movies.stream()
                .filter(m -> m.getDirector().equalsIgnoreCase(director))
                .collect(Collectors.toList());
    }

    public List<Movie> findByRatingAbove(double minRating) {
        return movies.stream()
                .filter(m -> m.getRating() > minRating)
                .collect(Collectors.toList());
    }

    public List<Movie> findShortMovies(int maxMinutes) {
        return movies.stream()
                .filter(m -> m.getDuration() < maxMinutes)
                .collect(Collectors.toList());
    }

    public List<Movie> findTitlesStartingWith(String prefix) {
        return movies.stream()
                .filter(m -> m.getTitle().startsWith(prefix))
                .collect(Collectors.toList());
    }

    public Set<String> getDistinctDirectors() {
        return movies.stream()
                .map(Movie::getDirector)
                .collect(Collectors.toSet());
    }

    public List<Movie> findByGenres(String... genres) {
        List<String> genreList = Arrays.asList(genres);
        return movies.stream()
                .filter(m -> genreList.contains(m.getGenre()))
                .collect(Collectors.toList());
    }

    public List<Movie> findByReleaseRange(int start, int end) {
        return movies.stream()
                .filter(m -> m.getReleaseYear() >= start && m.getReleaseYear() <= end)
                .collect(Collectors.toList());
    }

    public List<Movie> findByRatingBetween(double min, double max) {
        return movies.stream()
                .filter(m -> m.getRating() >= min && m.getRating() <= max)
                .collect(Collectors.toList());
    }

    // ===== Intermediate Operations =====
    public List<Movie> sortByYearAsc() {
        return movies.stream()
                .sorted(Comparator.comparingInt(Movie::getReleaseYear))
                .collect(Collectors.toList());
    }

    public List<Movie> sortByRatingDesc() {
        return movies.stream()
                .sorted(Comparator.comparingDouble(Movie::getRating).reversed())
                .collect(Collectors.toList());
    }

    public List<Movie> topRatedMovies(int n) {
        return sortByRatingDesc().stream().limit(n).collect(Collectors.toList());
    }

    public List<Movie> latestMovies(int n) {
        return sortByYearAsc().stream()
                .sorted(Comparator.comparingInt(Movie::getReleaseYear).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    public List<Movie> sortByTitle() {
        return movies.stream()
                .sorted(Comparator.comparing(Movie::getTitle))
                .collect(Collectors.toList());
    }

    public List<Movie> shortestMovies(int n) {
        return movies.stream()
                .sorted(Comparator.comparingInt(Movie::getDuration))
                .limit(n)
                .collect(Collectors.toList());
    }

    public List<Movie> sortByGenreThenRating() {
        return movies.stream()
                .sorted(Comparator.comparing(Movie::getGenre)
                        .thenComparing(Comparator.comparingDouble(Movie::getRating).reversed()))
                .collect(Collectors.toList());
    }

    public double averageRating() {
        return movies.stream()
                .mapToDouble(Movie::getRating)
                .average().orElse(0.0);
    }

    public int longestMovieDuration() {
        return movies.stream()
                .mapToInt(Movie::getDuration)
                .max().orElse(0);
    }

    public long totalMovies() {
        return movies.size();
    }

    // 1. Count the number of movies in each genre
    public Map<String, Long> countMoviesPerGenre() {
        return movies.stream()
                .collect(Collectors.groupingBy(Movie::getGenre, Collectors.counting()));
    }

    // 2. Find the highest-rated movie in each genre
    public Map<String, Optional<Movie>> highestRatedMoviePerGenre() {
        return movies.stream()
                .collect(Collectors.groupingBy(Movie::getGenre,
                        Collectors.maxBy(Comparator.comparingDouble(Movie::getRating))));
    }

    // 3. Find the lowest-rated movie of director Steven Spielberg
    public Optional<Movie> lowestRatedBySpielberg() {
        return movies.stream()
                .filter(m -> m.getDirector().equalsIgnoreCase("Steven Spielberg"))
                .min(Comparator.comparingDouble(Movie::getRating));
    }

    // 4. Calculate the sum of durations of all Action movies
    public int sumOfActionDurations() {
        return movies.stream()
                .filter(m -> m.getGenre().equalsIgnoreCase("Action"))
                .mapToInt(Movie::getDuration)
                .sum();
    }

    // 5. Find the oldest movie in the database
    public Optional<Movie> oldestMovie() {
        return movies.stream()
                .min(Comparator.comparingInt(Movie::getReleaseYear));
    }

    // 6. Find the newest movie in the database
    public Optional<Movie> newestMovie() {
        return movies.stream()
                .max(Comparator.comparingInt(Movie::getReleaseYear));
    }

    // 7. Group movies by genre
    public Map<String, List<Movie>> groupByGenre() {
        return movies.stream()
                .collect(Collectors.groupingBy(Movie::getGenre));
    }

    // 8. Group movies by director
    public Map<String, List<Movie>> groupByDirector() {
        return movies.stream()
                .collect(Collectors.groupingBy(Movie::getDirector));
    }

    // 9. Partition movies into two lists: rating ≥ 8 and rating < 8
    public Map<Boolean, List<Movie>> partitionByRating() {
        return movies.stream()
                .collect(Collectors.partitioningBy(m -> m.getRating() >= 8.0));
    }

    // 10. Group movies by release decade (e.g., 1990s, 2000s)
    public Map<String, List<Movie>> groupByDecade() {
        return movies.stream()
                .collect(Collectors.groupingBy(m -> (m.getReleaseYear() / 10) * 10 + "s"));
    }
    // 11. Find the number of movies released per director
    public Map<String, Long> countMoviesPerDirector() {
        return movies.stream()
                .collect(Collectors.groupingBy(Movie::getDirector, Collectors.counting()));
    }

    // 12. Find the average rating per genre
    public Map<String, Double> averageRatingPerGenre() {
        return movies.stream()
                .collect(Collectors.groupingBy(Movie::getGenre, Collectors.averagingDouble(Movie::getRating)));
    }

    // 13. Find the longest movie per genre
    public Map<String, Optional<Movie>> longestMoviePerGenre() {
        return movies.stream()
                .collect(Collectors.groupingBy(Movie::getGenre,
                        Collectors.maxBy(Comparator.comparingInt(Movie::getDuration))));
    }

    // 14. Partition movies into short (<120 min) and long (≥120 min)
    public Map<Boolean, List<Movie>> partitionByShortLong() {
        return movies.stream()
                .collect(Collectors.partitioningBy(m -> m.getDuration() < 120));
    }

    // 15. Check if all movies have rating above 5
    public boolean allMoviesAbove5() {
        return movies.stream().allMatch(m -> m.getRating() > 5);
    }

    // 16. Check if any movie is directed by Quentin Tarantino
    public boolean anyTarantinoMovie() {
        return movies.stream()
                .anyMatch(m -> m.getDirector().equalsIgnoreCase("Quentin Tarantino"));
    }

    // 17. Find the first movie released after 2010
    public Optional<Movie> firstMovieAfter2010() {
        return movies.stream()
                .filter(m -> m.getReleaseYear() > 2010)
                .findFirst();
    }

    // 18. Find the last movie (by release year) in the database
    public Optional<Movie> lastMovieByReleaseYear() {
        return movies.stream()
                .sorted(Comparator.comparingInt(Movie::getReleaseYear).reversed())
                .findFirst();
    }

    // 19. Find duplicate movie titles, if any
    public Set<String> findDuplicateTitles() {
        return movies.stream()
                .collect(Collectors.groupingBy(Movie::getTitle, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());
    }

    // 20. List all movie titles in uppercase
    public List<String> titlesInUppercase() {
        return movies.stream()
                .map(m -> m.getTitle().toUpperCase())
                .collect(Collectors.toList());
    }

    // 21. Concatenate all movie titles into a single string separated by commas
    public String concatenateTitles() {
        return movies.stream()
                .map(Movie::getTitle)
                .collect(Collectors.joining(", "));
    }
    //22.	Find the movie with the highest rating using reduce().
    public OptionalDouble highestRating(){
        return movies.stream()
                .mapToDouble(x->x.getRating())
                .reduce(Double::max);
    }
    //23.	Count movies containing a specific keyword in the title.
    public long countTitleKeyword(String keyword) {
        return movies.stream()
                .filter(m -> m.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .count();
    }

    //24.	Find directors who have directed more than 3 movies
    public List<String> directorsWithMoreThan3Movies() {
        return movies.stream()
                .collect(Collectors.groupingBy(Movie::getDirector, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() > 3)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
    //25.	Find the average duration of movies in the Horror genre.
    public double averageHorrorDuration() {
        return movies.stream()
                .filter(m -> m.getGenre().equalsIgnoreCase("Horror"))
                .mapToInt(Movie::getDuration)
                .average().orElse(0.0);
    }
    // 26. List all genres available in the database without duplicates
    public List<String> distinctGenres() {
        return movies.stream()
                .map(Movie::getGenre)
                .distinct()
                .collect(Collectors.toList());
    }
    //27.	Sort movies by rating, then filter top 3 per genre.
    public Map<String, List<Movie>> top3MoviesPerGenre() {
        return movies.stream()
                .collect(Collectors.groupingBy(Movie::getGenre,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparingDouble(Movie::getRating).reversed())
                                        .limit(3)
                                        .collect(Collectors.toList())
                        )));
    }
    //28.
    public List<Movie> ratingAboveAverage() {
        double avg = averageRating();
        return movies.stream().filter(m -> m.getRating() > avg).collect(Collectors.toList());
    }
    //29.
    public List<Movie> releasedInLeapYears() {
        return movies.stream()
                .filter(m -> {
                    int year = m.getReleaseYear();
                    return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                }).collect(Collectors.toList());
    }
    //30.
    public List<Movie> palindromicTitles() {
        return movies.stream()
                .filter(m -> {
                    String title = m.getTitle().replaceAll("\\s+", "").toLowerCase();
                    return new StringBuilder(title).reverse().toString().equals(title);
                })
                .collect(Collectors.toList());

    }
}
