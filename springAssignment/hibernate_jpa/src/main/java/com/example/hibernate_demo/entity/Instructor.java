package com.example.hibernate_demo.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name="instructor")
public class Instructor {
	
	@Column 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long instructorId;
	@Column
	private String name;
	@Column
	private String qualification;
	@Column
	private int experience;
	
	@OneToMany(mappedBy = "instructor" , cascade = {CascadeType.PERSIST,CascadeType.MERGE,
													CascadeType.REFRESH,CascadeType.DETACH})
	private List<Course> course;
	
}
