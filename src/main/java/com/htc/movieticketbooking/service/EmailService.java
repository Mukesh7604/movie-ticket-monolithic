package com.htc.movieticketbooking.service;

import java.io.IOException;
import java.util.List;

import com.htc.movieticketbooking.entity.Booking;
import com.itextpdf.text.DocumentException;

public interface EmailService {
	 void sendEmail(Booking booking,List<String> seatno) throws IOException, DocumentException;
}
