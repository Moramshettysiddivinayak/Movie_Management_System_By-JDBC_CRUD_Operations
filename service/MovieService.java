package com.codegnan.service;

import java.util.List;

import com.codegnan.exceptions.MovieNotFoundException;
import com.codegnan.model.Movie;



public interface MovieService {
	void addMovie(Movie movie1);

	List<Movie> getAllMovies();

	Movie getMovieById(int id) throws MovieNotFoundException;

	void updateMovie(Movie movie1) throws MovieNotFoundException;

	void deleteMovieById(int id) throws MovieNotFoundException;

}
