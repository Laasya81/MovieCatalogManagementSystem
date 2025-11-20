package Movie;

import java.time.Year;
import java.util.*;
import java.util.stream.Collectors;

public class MovieImp {

    public class Imp implements InterfaceMovie {
        private final List<Movie> movies;

        public Imp(List<Movie> movies) {
            this.movies = movies != null ? new ArrayList<>(movies) : new ArrayList<>();
        }

        @Override
        public List<Movie> moviesReleasedAfter(int year) {
            return movies.stream().filter(m -> m.getReleaseYear() > year).collect(Collectors.toList());
        }

        @Override
        public List<String> titlesByGenre(String genre) {
            return movies.stream().filter(m -> genre.equalsIgnoreCase(m.getGenre()))
                    .map(Movie::getTitle).collect(Collectors.toList());
        }

        @Override
        public List<Movie> moviesByDirector(String director) {
            return movies.stream().filter(m -> director.equalsIgnoreCase(m.getDirector())).collect(Collectors.toList());
        }

        @Override
        public List<Movie> moviesWithRatingHigherThan(double rating) {
            return movies.stream().filter(m -> m.getRating() > rating).collect(Collectors.toList());
        }

        @Override
        public List<Movie> moviesShorterThan(int minutes) {
            return movies.stream().filter(m -> m.getDuration() < minutes).collect(Collectors.toList());
        }

        @Override
        public List<Movie> moviesTitleStartsWith(String prefix) {
            return movies.stream().filter(m -> m.getTitle().startsWith(prefix)).collect(Collectors.toList());
        }

        @Override
        public Set<String> distinctDirectors() {
            return movies.stream().map(Movie::getDirector).collect(Collectors.toSet());
        }

        @Override
        public List<Movie> moviesByAnyGenre(Set<String> genres) {
            return movies.stream().filter(m -> genres.contains(m.getGenre())).collect(Collectors.toList());
        }

        @Override
        public List<Movie> moviesReleasedInDecade(int decadeStart) {
            int end = decadeStart + 9;
            return movies.stream().filter(m -> m.getReleaseYear() >= decadeStart && m.getReleaseYear() <= end)
                    .collect(Collectors.toList());
        }

        @Override
        public List<Movie> moviesWithRatingBetween(double low, double high) {
            return movies.stream().filter(m -> m.getRating() >= low && m.getRating() <= high).collect(Collectors.toList());
        }

        @Override
        public List<Movie> sortByReleaseYearAsc() {
            return movies.stream().sorted(Comparator.comparingInt(Movie::getReleaseYear)).collect(Collectors.toList());
        }

        @Override
        public List<Movie> sortByRatingDesc() {
            return movies.stream().sorted(Comparator.comparingDouble(Movie::getRating).reversed()).collect(Collectors.toList());
        }

        @Override
        public List<Movie> topNByRating(int n) {
            return sortByRatingDesc().stream().limit(n).collect(Collectors.toList());
        }

        @Override
        public List<Movie> latestNMovies(int n) {
            return movies.stream().sorted(Comparator.comparingInt(Movie::getReleaseYear).reversed()).limit(n)
                    .collect(Collectors.toList());
        }

        @Override
        public List<Movie> sortByTitle() {
            return movies.stream().sorted(Comparator.comparing(Movie::getTitle)).collect(Collectors.toList());
        }

        @Override
        public List<Movie> shortestNMovies(int n) {
            return movies.stream().sorted(Comparator.comparingInt(Movie::getDuration)).limit(n).collect(Collectors.toList());
        }

        @Override
        public Map<String, List<Movie>> groupByGenreThenSortByRating() {
            return movies.stream().collect(Collectors.groupingBy(Movie::getGenre,
                    Collectors.collectingAndThen(Collectors.toList(),
                            list -> list.stream().sorted(Comparator.comparingDouble(Movie::getRating).reversed())
                                    .collect(Collectors.toList()))));
        }

        @Override
        public double averageRating() {
            return movies.stream().mapToDouble(Movie::getRating).average().orElse(0.0);
        }

        @Override
        public long totalMoviesCount() {
            return movies.size();
        }

        @Override
        public Map<String, Long> countByGenre() {
            return movies.stream().collect(Collectors.groupingBy(Movie::getGenre, Collectors.counting()));
        }

        @Override
        public Map<String, Optional<Movie>> highestRatedMovieByGenre() {
            return movies.stream().collect(Collectors.groupingBy(Movie::getGenre,
                    Collectors.maxBy(Comparator.comparingDouble(Movie::getRating))));
        }

        @Override
        public Optional<Movie> lowestRatedMovieByDirector(String director) {
            return movies.stream().filter(m -> director.equalsIgnoreCase(m.getDirector()))
                    .min(Comparator.comparingDouble(Movie::getRating));
        }

        @Override
        public int totalDurationByGenre(String genre) {
            return movies.stream().filter(m -> genre.equalsIgnoreCase(m.getGenre()))
                    .mapToInt(Movie::getDuration).sum();
        }

        @Override
        public Optional<Movie> oldestMovie() {
            return movies.stream().min(Comparator.comparingInt(Movie::getReleaseYear));
        }

        @Override
        public Optional<Movie> newestMovie() {
            return movies.stream().max(Comparator.comparingInt(Movie::getReleaseYear));
        }

        @Override
        public Map<String, List<Movie>> groupByGenre() {
            return movies.stream().collect(Collectors.groupingBy(Movie::getGenre));
        }

        @Override
        public Map<String, List<Movie>> groupByDirector() {
            return movies.stream().collect(Collectors.groupingBy(Movie::getDirector));
        }

        @Override
        public Map<Boolean, List<Movie>> partitionByRating(double pivot) {
            return movies.stream().collect(Collectors.partitioningBy(m -> m.getRating() >= pivot));
        }

        @Override
        public Map<String, List<Movie>> groupByReleaseDecade() {
            return movies.stream().collect(Collectors.groupingBy(m -> (m.getReleaseYear() / 10 * 10) + "s"));
        }

        @Override
        public Map<String, Long> moviesPerDirectorCount() {
            return movies.stream().collect(Collectors.groupingBy(Movie::getDirector, Collectors.counting()));
        }

        @Override
        public Map<String, Double> averageRatingPerGenre() {
            return movies.stream().collect(Collectors.groupingBy(Movie::getGenre,
                    Collectors.averagingDouble(Movie::getRating)));
        }

        @Override
        public Map<String, Optional<Movie>> longestMoviePerGenre() {
            return movies.stream().collect(Collectors.groupingBy(Movie::getGenre,
                    Collectors.maxBy(Comparator.comparingInt(Movie::getDuration))));
        }

        @Override
        public Map<Boolean, List<Movie>> partitionByDuration(int pivotMinutes) {
            return movies.stream().collect(Collectors.partitioningBy(m -> m.getDuration() >= pivotMinutes));
        }

        @Override
        public boolean allMoviesAboveRating(double rating) {
            return movies.stream().allMatch(m -> m.getRating() > rating);
        }

        @Override
        public boolean anyMovieByDirector(String director) {
            return movies.stream().anyMatch(m -> director.equalsIgnoreCase(m.getDirector()));
        }

        @Override
        public Optional<Movie> firstMovieReleasedAfter(int year) {
            return movies.stream().filter(m -> m.getReleaseYear() > year).findFirst();
        }

        @Override
        public Optional<Movie> lastMovieByReleaseYear() {
            return movies.stream().max(Comparator.comparingInt(Movie::getReleaseYear));
        }

        @Override
        public Set<String> duplicateTitles() {
            Set<String> duplicates = new HashSet<>();
            Set<String> seen = new HashSet<>();
            for (Movie m : movies) {
                if (!seen.add(m.getTitle())) duplicates.add(m.getTitle());
            }
            return duplicates;
        }

        @Override
        public List<String> allTitlesUppercase() {
            return movies.stream().map(m -> m.getTitle().toUpperCase()).collect(Collectors.toList());
        }

        @Override
        public String joinAllTitles() {
            return movies.stream().map(Movie::getTitle).collect(Collectors.joining(", "));
        }

        @Override
        public Optional<Movie> highestRatedUsingReduce() {
            return movies.stream().reduce((m1, m2) -> m1.getRating() >= m2.getRating() ? m1 : m2);
        }

        @Override
        public long countTitlesContaining(String keyword) {
            return movies.stream().filter(m -> m.getTitle().toLowerCase().contains(keyword.toLowerCase())).count();
        }

        @Override
        public Set<String> directorsWithMoreThanNMovies(long n) {
            return movies.stream()
                    .collect(Collectors.groupingBy(Movie::getDirector, Collectors.counting()))
                    .entrySet().stream().filter(e -> e.getValue() > n)
                    .map(Map.Entry::getKey).collect(Collectors.toSet());
        }

        @Override
        public double averageDurationByGenre(String genre) {
            return movies.stream().filter(m -> genre.equalsIgnoreCase(m.getGenre()))
                    .mapToInt(Movie::getDuration).average().orElse(0);
        }

        @Override
        public Set<String> allGenresDistinct() {
            return movies.stream().map(Movie::getGenre).collect(Collectors.toSet());
        }

        @Override
        public Map<String, List<Movie>> topNPerGenreByRating(int n) {
            return movies.stream().collect(Collectors.groupingBy(Movie::getGenre,
                    Collectors.collectingAndThen(Collectors.toList(),
                            list -> list.stream().sorted(Comparator.comparingDouble(Movie::getRating).reversed())
                                    .limit(n).collect(Collectors.toList()))));
        }

        @Override
        public List<Movie> moviesAboveAverageRating() {
            double avg = averageRating();
            return movies.stream().filter(m -> m.getRating() > avg).collect(Collectors.toList());
        }

        @Override
        public List<Movie> moviesReleasedInLeapYears() {
            return movies.stream().filter(m -> Year.isLeap(m.getReleaseYear())).collect(Collectors.toList());
        }

        @Override
        public List<Movie> palindromicTitles() {
            return movies.stream().filter(m -> {
                String s = m.getTitle().replaceAll("[^A-Za-z0-9]", "").toLowerCase();
                return s.equals(new StringBuilder(s).reverse().toString());
            }).collect(Collectors.toList());
        }
    }
}
