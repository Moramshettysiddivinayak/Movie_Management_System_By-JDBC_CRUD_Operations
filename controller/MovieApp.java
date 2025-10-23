package com.codegnan.controller;

import java.util.List;
import java.util.Scanner;

import com.codegnan.exceptions.MovieNotFoundException;
import com.codegnan.model.Movie;
import com.codegnan.service.MovieService;
import com.codegnan.service.MovieServiceImpl;

public class MovieApp {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n;
	MovieService ms = new MovieServiceImpl();
	do {
		System.out.println("\n==== MOVIE MANAGEMENT SYSTEM ====");
        System.out.println("1. Add Movie");
        System.out.println("2. View All Movies");
        System.out.println("3. Find Employee By Id");
        System.out.println("4. Update Movie Rating");
        System.out.println("5. Delete Movie");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
        n=sc.nextInt();
		 if(n==6) {
			 System.out.println("Exited");
			 break;
		 }
		switch(n) {
		case 1:
			System.out.println("Enter Movie Id :");
			 int id=sc.nextInt();
			 sc.nextLine();
			 System.out.println("Enter Movie Title :");
			 String title=sc.nextLine();
			 System.out.println("Enter Movie Genre :");
			 String genre=sc.nextLine();
			 System.out.println("Enter Movie Rating :");
			 double rating=sc.nextDouble();
			 System.out.println("Enter Movie Duration :");
			 double duration=sc.nextDouble();
			 Movie mov=new Movie(id,title,genre,rating,duration);
			 ms.addMovie(mov);
			 break;
			
		case 2:
			List<Movie>movList=ms.getAllMovies();
			 for(Movie m:movList) {
				 System.out.println(m);
			 }
			 if(movList.size()==0) {
				 System.out.println("No movies In Data Base.");
			 }
			 break;
			 
		case 3:
			System.out.println("Enter the id of The Movie to Find :");
			 int fid=sc.nextInt();
			 try {
				System.out.println(ms.getMovieById(fid));
			} catch (MovieNotFoundException e1) {
				
				e1.printStackTrace();
			}
			break;
			
		case 4:
			 System.out.println("Enter Movie Id :");
			 int uid=sc.nextInt();
			 sc.nextLine();
			 System.out.println("Enter Movie Title :");
			 String utitle=sc.nextLine();
			 System.out.println("Enter Movie genre :");
			 String ugenre=sc.nextLine();
			 System.out.println("Enter Movie Rating :");
			 Double urating=sc.nextDouble();
			 System.out.println("Enter Movie Duration :");
			 Double uduration=sc.nextDouble();
			 
			 
			 Movie umov=new Movie(uid,utitle,ugenre,urating,uduration);
			 try {
				ms.updateMovie(umov);
			} catch (MovieNotFoundException e1) {
				
				e1.printStackTrace();
			}
			break;
			
		case 5:
			System.out.println("Enter Movie Id To delete :");
			 int did=sc.nextInt();
			 try {
				ms.deleteMovieById(did);
			} catch (MovieNotFoundException e1) {
				
				e1.printStackTrace();
			}
		default:
			System.out.println("Enter Correct choice.");
		}
	}while(n!=6);
	sc.close();
}
}
