package com.htc.movieticketbooking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.PropertySource;
import org.springframework.web.bind.annotation.CrossOrigin;

@EnableAspectJAutoProxy
@SpringBootApplication
@PropertySource("classpath:message.properties")
public class MovieticketbookingApplication {
//samm
	public static void main(String[] args) {
		SpringApplication.run(MovieticketbookingApplication.class, args);
	}

}
