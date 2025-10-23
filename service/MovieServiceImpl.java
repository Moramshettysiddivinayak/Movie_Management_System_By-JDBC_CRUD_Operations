package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.MovieDao;
import com.codegnan.dao.MovieDaoImpl;
import com.codegnan.exceptions.MovieNotFoundException;
import com.codegnan.model.Movie;

public class MovieServiceImpl implements MovieService{
MovieDao dao = new MovieDaoImpl();
	@Override
	public void addMovie(Movie movie1) {
		dao.save(movie1);
		
	}

	@Override
	public List<Movie> getAllMovies() {
		return dao.findAll();
	}

	@Override
	public Movie getMovieById(int id) throws MovieNotFoundException {
		return dao.findById(id);
	}

	@Override
	public void updateMovie(Movie movie1) throws MovieNotFoundException {
		dao.update(movie1);
		
	}

	@Override
	public void deleteMovieById(int id) throws MovieNotFoundException {
		dao.deleteById(id);
		
	}
}

