package com.htc.movieticketbooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.htc.movieticketbooking.entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer> {


}
