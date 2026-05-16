package com.htc.movieticketbooking.entity;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "622442-show")
public class Show extends BaseEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int showId;

	@ManyToOne
	@JoinColumn(name = "screen_id", nullable = false)
	private Screen screen;

	@ManyToOne
	@JoinColumn(name = "movie_id", nullable = false)
	private Movie movie;

	@Column(nullable = false)
	private LocalDate date;

	@Column(nullable = false)
	@JsonFormat(pattern = "HH:mm:ss")
	private LocalTime showTime;

	@Column(nullable = false)
	private int availableSeats;

	@Column(nullable = false)
	private double price;

	@JsonIgnore
	@OneToMany(mappedBy = "show", cascade = CascadeType.ALL)
	private List<Ticket> tickets;

	@JsonIgnore
	@OneToMany(mappedBy = "show", cascade = CascadeType.ALL)
	private List<Seat> seats;

}
