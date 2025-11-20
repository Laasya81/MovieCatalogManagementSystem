package Movie;

public class Movie {
        private String title;
        private String genre;
        private String director;
        private int releaseYear;
        private double rating;
        private int duration;
        private static int count = 0;

        public Movie(String title, String genre, String director, int releaseYear, double rating, int duration) {
            this.title = title;
            this.genre = genre;
            this.director = director;
            this.releaseYear = releaseYear;
            this.rating = rating;
            this.duration = duration;
            count++;
        }

        // Getters
        public String getTitle() { return title; }
        public String getGenre() { return genre; }
        public String getDirector() { return director; }
        public int getReleaseYear() { return releaseYear; }
        public double getRating() { return rating; }
        public int getDuration() { return duration; }

        // Setters
        public void setTitle(String title) { this.title = title; }
        public void setGenre(String genre) { this.genre = genre; }
        public void setDirector(String director) { this.director = director; }
        public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }
        public void setRating(double rating) { this.rating = rating; }
        public void setDuration(int duration) { this.duration = duration; }

        public static int getMovieCount() { return count; }

        @Override
        public String toString() {
            return String.format("%s (%d) - %s | %s | %.1f⭐ | %d min",
                    title, releaseYear, genre, director, rating, duration);
        }
    }
