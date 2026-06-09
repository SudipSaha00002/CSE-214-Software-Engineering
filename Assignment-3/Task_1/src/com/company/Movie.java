package com.company;

public class Movie {
    private String name;
    private String genre;

    public Movie(String name, String genre) {
        this.name = name;
        this.genre = genre.toLowerCase();;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }
}
