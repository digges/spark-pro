package entity;

public class Show {
    int showId;
    int movieId;
    int theaterid;
    String timing;
    int availableSeats;

    public int getShowId() {
        return showId;
    }

    public void setShowId(int showId) {
        this.showId = showId;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public int getTheaterid() {
        return theaterid;
    }

    public void setTheaterid(int theaterid) {
        this.theaterid = theaterid;
    }

    public String getTiming() {
        return timing;
    }

    public void setTiming(String timing) {
        this.timing = timing;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public Show(int showId, int movieId, int theaterid, String timing, int availableSeats) {
        this.showId = showId;
        this.movieId = movieId;
        this.theaterid = theaterid;
        this.timing = timing;
        this.availableSeats = availableSeats;
    }
}
