package com.company;

import java.util.ArrayList;
import java.util.List;

public class User implements Subscriber{
    private String username;
    private List<String> genres;

    public User(String username) {
        this.username = username;
        this.genres = new ArrayList();
    }

    //    public void notify(final Movie movie) {
//        // Create a new thread to send notification
//        new Thread(new Runnable() {
//            @Override
//            public void run() {
//                System.out.println(username + " received notification: New " +
//                        movie.getGenre() + " movie - " + movie.getName());
//            }
//        }).start();
//    }
    @Override
    public void notify(final Movie movie) {
        System.out.println(username + " received notification of New " +
                movie.getGenre() + " movie - " + movie.getName());
    }

    @Override
    public void addGenre(String genre) {
        genres.add(genre.toLowerCase());
    }

    @Override
    public void removeGenre(String genre) {
        genres.remove(genre.toLowerCase());
    }

    @Override
    public List<String> getGenres() {
        return genres;
    }

    public String getName() {
        return username;
    }
}
