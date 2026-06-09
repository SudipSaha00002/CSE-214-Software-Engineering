package com.company;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class DesiFlix {
    public static void main(String[] args) {
        MovieNotify notify = new MovieNotify();
        Scanner scanner = new Scanner(System.in);
//       Map<String, User> users = new HashMap();
//        User user1 = new User("Sudip");
//        User user2 = new User("Sumit");
//        User user3 = new User("User3");
//
//        users.put(user1.getName(), user1);
//        users.put(user2.getName(), user2);
//        users.put(user3.getName(), user3);
//
//        for (User user : users.values()) {
//            notify.addSubscriber(user);
//        }
//        while (true) {
//            System.out.println("Enter your username to log in or type 'exit':");
//            String username = scanner.nextLine();
//
//            if (username.equalsIgnoreCase("exit")) {
//                break;
//            }
//
//            User user = users.get(username);
//            if (user != null) {
//                Genres(user);
//            } else {
//                System.out.println("User not found.");
//            }
//        }
//
//        while (true) {
//            System.out.println("Enter movie name or type 'exit':");
//            String movieName = scanner.nextLine();
//            if (movieName.equalsIgnoreCase("exit")) {
//                break;
//            }
//
//            System.out.println("Enter the genre of the movie:");
//            String movieGenre = scanner.nextLine();
//
//            Movie movie = new Movie(movieName, movieGenre);
//            notify.uploadMovie(movie);
//        }
//
//        scanner.close();
//    }
//
//    private static void Genres(User user) {
//        Scanner scanner = new Scanner(System.in);
//        showCurrentGenres(user);
//        while (true) {
//            System.out.println("Choose an option:");
//            System.out.println("1. Add genre");
//            System.out.println("2. Remove genre");
//            System.out.println("3. Exit");
//
//            String choice = scanner.nextLine();
//
//            if (choice.equals("1")) {
//                addGenre(user);
//            } else if (choice.equals("2")) {
//                removeGenre(user);
//            } else if (choice.equals("3")) {
//                break;
//            } else {
//                System.out.println("Invalid choice.");
//            }
//        }
//    }
//
//    private static void addGenre(User user) {
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Choose a genre:");
//        System.out.println("1. Comedy");
//        System.out.println("2. Horror");
//        System.out.println("3. Thriller");
//
//        String genreChoice = scanner.nextLine();
//
//        if ("1".equals(genreChoice)) {
//            user.addGenre("Comedy");
//            System.out.println("Comedy added.");
//        } else if ("2".equals(genreChoice)) {
//            user.addGenre("Horror");
//            System.out.println("Horror added.");
//        } else if ("3".equals(genreChoice)) {
//            user.addGenre("Thriller");
//            System.out.println("Thriller added.");
//        } else {
//            System.out.println("Invalid choice.");
//        }
//
//        showCurrentGenres(user);
//    }
//
//    private static void removeGenre(User user) {
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Choose a genre to remove:");
//        System.out.println("1. Comedy");
//        System.out.println("2. Horror");
//        System.out.println("3. Thriller");
//
//        String genreChoice = scanner.nextLine();
//
//        if ("1".equals(genreChoice)) {
//            user.removeGenre("Comedy");
//            System.out.println("Comedy has removed.");
//        } else if ("2".equals(genreChoice)) {
//            user.removeGenre("Horror");
//            System.out.println("Horror has removed.");
//        } else if ("3".equals(genreChoice)) {
//            user.removeGenre("Thriller");
//            System.out.println("Thriller has removed.");
//        } else {
//            System.out.println("Invalid choice.");
//        }
//
//        showCurrentGenres(user);
//    }
//
//    private static void showCurrentGenres(User user) {
//        System.out.println("Current favorite genres for " + user.getName() + ": " + user.getGenres());
//    }

            User user1 = new User("Sudip");
            User user2 = new User("Sumit");
            User user3 = new User("User3");

            notify.addSubscriber(user1);
            notify.addSubscriber(user2);
            notify.addSubscriber(user3);

            user1.addGenre("Thriller");
            user2.addGenre("Horror");
            user3.addGenre("Thriller");
            user3.addGenre("Comedy");

            notify.uploadMovie(new Movie("A", "Thriller"));
            notify.uploadMovie(new Movie("B", "Horror"));
            notify.uploadMovie(new Movie("C", "Comedy"));
            notify.uploadMovie(new Movie("D", "Comedy"));
    }
}

