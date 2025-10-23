package com.codegnan.dao;

import java.util.List;

import com.codegnan.exceptions.MovieNotFoundException;
import com.codegnan.model.Movie;


public interface MovieDao {
	void save(Movie movie1 );
	List<Movie> findAll();
	Movie findById(int id) throws MovieNotFoundException;
	void update(Movie movie1) throws MovieNotFoundException;
	void deleteById(int id) throws MovieNotFoundException;
}
