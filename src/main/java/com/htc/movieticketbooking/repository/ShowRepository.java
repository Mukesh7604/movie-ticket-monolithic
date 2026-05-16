package com.htc.movieticketbooking.repository;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.htc.movieticketbooking.dto.ShowDTO;
import com.htc.movieticketbooking.entity.Screen;
import com.htc.movieticketbooking.entity.Show;

@Repository
public interface ShowRepository extends JpaRepository<Show, Integer> {

   // List<Show> findByScreen_ScreenId(int screenId);

   

	//Optional<Show> findByScreenAndShowTime(Screen screen, LocalTime showTime);

}	

	
