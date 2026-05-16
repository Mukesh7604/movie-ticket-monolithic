package com.htc.movieticketbooking.entity;

import java.util.List;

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
@Table(name = "622442-screen")
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Screen extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int screenId;

	@Column(nullable = false)
	private String screenName;

	@Column(nullable = false)
    private int totalSeats;
	
	@ManyToOne
	@JoinColumn(name = "theater_id")
	private Theater theater;

	@JsonIgnore
	@OneToMany(mappedBy = "screen", cascade = CascadeType.ALL)
	private List<Show> shows;
	
	
}
