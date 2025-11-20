package MovieCatalog;

public class Movie {
    String title;
    String genre;
    String director;
    int releaseYear;
    double rating;
    int duration;

    //static variable(moviecounter)
    static int movieCounter = 0;

    public Movie(String title, String genre, String director, int releaseYear, double rating, int duration){
        this.title=title;
        this.genre=genre;
        this.director=director;
        this.releaseYear=releaseYear;
        this.rating=rating;
        this.duration=duration;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    // Static method to get total movies
    public static int getMovieCount() {
        return movieCounter;
    }
    @Override
    public String toString(){
        return ("title -- "+title+ "genre -- "+genre+"director -- "+director+"releaseYear -- "+releaseYear+"rating -- "+rating+"duration -- "+duration);
    }
}