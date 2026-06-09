package com.company;

import java.util.List;

public interface Subscriber {
    void notify(Movie movie);
    void addGenre(String genre);
    void removeGenre(String genre);
    List<String> getGenres();
}
