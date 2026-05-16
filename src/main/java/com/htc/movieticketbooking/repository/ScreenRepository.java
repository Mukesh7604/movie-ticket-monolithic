package com.htc.movieticketbooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.htc.movieticketbooking.entity.Screen;

@Repository
public interface ScreenRepository extends JpaRepository<Screen, Integer> {

	@Query("SELECT s FROM Screen s WHERE s.theater.id = :theaterId")
    List<Screen> findByTheater(int theaterId);
	
	Screen findByScreenIdAndScreenName(int id,String screenName);
    
    Screen findByScreenName(String screenName);
    
   
}
