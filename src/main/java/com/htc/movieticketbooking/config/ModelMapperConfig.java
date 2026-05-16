package com.htc.movieticketbooking.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration

public class ModelMapperConfig {
//1
	@Bean
	public ModelMapper modelMapper() {
		return new ModelMapper();
	}
}