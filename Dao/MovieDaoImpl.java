package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.exceptions.MovieNotFoundException;
import com.codegnan.model.Movie;
import com.codegnan.util.MovieDBConnection;

public class MovieDaoImpl implements MovieDao {

	@Override
	public void save(Movie movie1) {
		String sql = "insert into movie(id,title,genre,rating,duration)values(?,?,?,?,?)";

		try (Connection con = MovieDBConnection.getConnection(); 
				PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setInt(1, movie1.getId());
			pst.setString(2, movie1.getTitle());
			pst.setString(3, movie1.getGenre());
			pst.setDouble(4, movie1.getRating());
			pst.setDouble(5, movie1.getDuration());
			

			pst.executeUpdate();
			System.out.println("Movie saved :" + movie1);

		} catch (SQLException e) {

			System.out.println("save failed :" + e.getMessage());
		}
		
	}

	@Override
	public List<Movie> findAll() {
		String sql = "select *from movie";
		List<Movie> movie2 = new ArrayList<>();
		try (Connection con = MovieDBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(sql)) {

			ResultSet rs = pst.executeQuery();

			while (rs.next()) {
				movie2.add(new Movie(rs.getInt(1), 
						rs.getString(2), 
						rs.getString(3),
						rs.getDouble(4),
						rs.getDouble(5)));

			}
		} catch (SQLException e) {

			System.out.println("Fetch all records failed :" + e.getMessage());

		}
		return movie2;

	}

	@Override
	public Movie findById(int id) throws MovieNotFoundException {
		String sql = "select *from movie where id=?";
		Movie em = null;
		try (Connection con = MovieDBConnection.getConnection(); 
				PreparedStatement pst = con.prepareStatement(sql)) {

			pst.setInt(1, id);
			ResultSet rs = pst.executeQuery();
			if (rs.next()) {
				return new Movie(
						rs.getInt(1),
						rs.getString(2),
						rs.getString(3), 
						rs.getDouble(4),
						rs.getDouble(5));
			} else {
				throw new MovieNotFoundException(" ID not found " + id);
			}
		} catch (SQLException e) {
			throw new MovieNotFoundException("Database Error :" + e.getMessage());
		}
	}

	@Override
	public void update(Movie movie1) throws MovieNotFoundException {
		String sql = "update movie set titlt=?,genre=?,rating=?,duration=? where id=?";
		boolean notfound = true;
		List<Movie> list = findAll();
		for (Movie mo : list) {
			if (mo.getId() == movie1.getId()) {
				notfound = false;
				try (Connection con = MovieDBConnection.getConnection();
						PreparedStatement pst = con.prepareStatement(sql)) {

					pst.setString(1, movie1.getTitle());
					pst.setString(2, movie1.getGenre());
					pst.setDouble(3, movie1.getRating());
					pst.setDouble(4, movie1.getDuration());
					pst.setInt(5, movie1.getId());
					int rowsAffected=pst.executeUpdate();
					if(rowsAffected==0) {
						throw new MovieNotFoundException("ID Not Found for update "+movie1.getId());
					}else {
						System.out.println("updated :"+movie1);
					}
				} catch (SQLException e) {

					System.out.println("Update failed :" + e.getMessage());
				}

			}

		}
		
	}

	@Override
	public void deleteById(int id) throws MovieNotFoundException {
	String sql = "delete from movie where id=?";
		
		try (Connection con = MovieDBConnection.getConnection();
				PreparedStatement pst = con.prepareStatement(sql)){
			pst.setInt(1, id);
			int rowsAffected=pst.executeUpdate();
			if(rowsAffected==0) {
				throw new MovieNotFoundException("ID Not Found for deletion"+id);
			}else {
				System.out.println("Deleted ID"+id);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

}
