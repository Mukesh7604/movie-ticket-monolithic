package com.htc.movieticketbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.htc.movieticketbooking.entity.Theater;
import java.util.List;



@Repository
public interface TheaterRepository extends JpaRepository<Theater, Integer> {

	
	Theater  findByTheaterName(String name);
	
	List<Theater>  findByLocation(String location);
	
	Theater findByTheaterNameAndLocation(String theaterName,String location);

	@Query("SELECT DISTINCT t FROM Theater t JOIN t.screens s WHERE t.location = ?1 GROUP BY t.id HAVING COUNT(s) > ?2")
	List<Theater> findByLocationWithMoreThanScreens(String location, int screenCount);

	
}
