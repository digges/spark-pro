package service;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class BookMyMovieApp {
    public static void main(String[] args) {
        BookMyMovieSys mbs=new BookMyMovieSys();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter City :");
        String city=sc.next();
        mbs.displayTheaters(city);
        System.out.println("Enter Theater Id and Movie Id:");
        int theaterId=sc.nextInt();
        int movieId=sc.nextInt();
        mbs.displauShows(movieId,theaterId);
        System.out.println("Enter Show Id and Number of Seats ");
        int showId=sc.nextInt();
        List<String> ss= Arrays.asList("A3","A4");
        mbs.bookticket(1,showId,ss);

    }
}
