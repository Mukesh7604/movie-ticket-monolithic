package com.htc.movieticketbooking.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.htc.movieticketbooking.entity.Booking;
import com.htc.movieticketbooking.enums.PaymentStatus;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Integer> {


    List<Booking> findByUsers_UserId(int userId);

    List<Booking> findByShow_ShowId(int showId);
		
	
}
