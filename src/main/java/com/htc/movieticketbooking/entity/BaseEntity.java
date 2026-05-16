package com.htc.movieticketbooking.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@MappedSuperclass
@Getter
@Setter
@ToString
public class BaseEntity {

	@Column(name = "date_created",nullable = false)
	private LocalDateTime dateCreated;
	
	@Column(name = "date_updated")
	private LocalDateTime dateUpdated;
	
	@PrePersist
	public void prePersist() {		
		this.dateCreated = LocalDateTime.now();
	}
	
	@PreUpdate
	public void preUpdate() {
		this.dateUpdated = LocalDateTime.now();
	}
}
