package com.htc.movieticketbooking.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.htc.movieticketbooking.entity.Users;


@Repository
public interface UserRepository extends JpaRepository<Users, Integer> {

	Users findByUserEmail(String email);
	
	Users  findByFirstNameAndLastName(String firstName,String lastName);

	Users findByUserEmailAndUserPassword(String userEmail,String userPassword);
	
	boolean existsByUserEmail(String userEmail);
}
