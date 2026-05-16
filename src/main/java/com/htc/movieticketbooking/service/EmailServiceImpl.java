package com.htc.movieticketbooking.service;


import java.io.File;
import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.htc.movieticketbooking.entity.Booking;
import com.htc.movieticketbooking.service.EmailService;
import com.htc.movieticketbooking.util.TicketPdfGenerator;
import com.itextpdf.text.DocumentException;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailServiceImpl implements EmailService {

	@Autowired
	private JavaMailSender javaMailSender;
	
	@Override
	public void sendEmail(Booking booking,List<String> seatno) throws IOException, DocumentException {
		 File pdfTicket = TicketPdfGenerator.generateTicketPdf(booking,seatno);

	        MimeMessage message = javaMailSender.createMimeMessage();
	        try {
	            MimeMessageHelper helper = new MimeMessageHelper(message, true);
	            helper.setTo(booking.getUsers().getUserEmail());
	            helper.setSubject("Your Movie Ticket Booking Details");
	            helper.setText("Dear " + booking.getUsers().getFirstName() + ",\n\nYour movie ticket is confirmed! Please find the attached ticket.\n\nThank you!");

	            helper.addAttachment(pdfTicket.getName(), pdfTicket);

	            javaMailSender.send(message);
	        } catch (MessagingException e) {
	            throw new RuntimeException("Failed to send email: " + e.getMessage(), e);
	        }
	    }

}
