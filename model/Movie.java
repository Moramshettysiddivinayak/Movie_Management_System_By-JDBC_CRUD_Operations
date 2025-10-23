package com.codegnan.model;

public class Movie {
	
private int id;
private String title;
private String genre;
private double rating;
private double duration;
public Movie() {
	super();
	// TODO Auto-generated constructor stub
}
public Movie(int id, String title, String genre, double rating, double duration) {
	super();
	this.id = id;
	this.title = title;
	this.genre = genre;
	this.rating = rating;
	this.duration = duration;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getTitle() {
	return title;
}
public void setTitle(String title) {
	this.title = title;
}
public String getGenre() {
	return genre;
}
public void setGenre(String genre) {
	this.genre = genre;
}
public double getRating() {
	return rating;
}
public void setRating(double rating) {
	this.rating = rating;
}
public double getDuration() {
	return duration;
}
public void setDuration(double duration) {
	this.duration = duration;
}
@Override
public String toString() {
	return "Movie [id=" + id + ", title=" + title + ", genre=" + genre + ", rating=" + rating + ", duration=" + duration
			+ "]";
}


}
