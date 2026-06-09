package com.company;

import java.util.ArrayList;
import java.util.List;

public class MovieNotify {
    private List<Subscriber> subscribers;

    public MovieNotify() {
        this.subscribers = new ArrayList();
    }

    public void addSubscriber(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void removeSubscriber(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

    public void uploadMovie(Movie movie) {
        System.out.println("New movie uploaded: " + movie.getName() + " (" + movie.getGenre() + ")");
        for (Subscriber subscriber : subscribers) {
            if (subscriber.getGenres().contains(movie.getGenre())) {
                subscriber.notify(movie);
            }
        }
    }
}
