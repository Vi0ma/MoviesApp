package com.example.projet_moviesapp_android;

public class MyMovieData {
    private String movieName;
    private String movieDate;
    private int movieImage;

    // CORRECTION : Le constructeur est maintenant dans le bon ordre (Nom, puis Date, puis Image)
    // Cela correspond exactement à ce que vous avez dans votre MainActivity ("Avengers", "2019"...)
    public MyMovieData(String movieName, String movieDate, int movieImage) {
        this.movieName = movieName;
        this.movieDate = movieDate;
        this.movieImage = movieImage;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getMovieDate() {
        return movieDate;
    }

    public void setMovieDate(String movieDate) {
        this.movieDate = movieDate;
    }

    public int getMovieImage() {
        return movieImage;
    }

    public void setMovieImage(int movieImage) {
        this.movieImage = movieImage;
    }
}