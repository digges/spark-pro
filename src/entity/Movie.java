package entity;

public class Movie {
    int movie_id;
    String title;
    String genere;
    String lang;
    int duration;

    public int getMovie_id() {
        return movie_id;
    }

    public void setMovie_id(int movie_id) {
        this.movie_id = movie_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenere() {
        return genere;
    }

    public void setGenere(String genere) {
        this.genere = genere;
    }

    public String getLang() {
        return lang;
    }

    public void setLang(String lang) {
        this.lang = lang;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public Movie(int movie_id, String title, String genere, String lang, int duration) {
        this.movie_id = movie_id;
        this.title = title;
        this.genere = genere;
        this.lang = lang;
        this.duration = duration;
    }

}
