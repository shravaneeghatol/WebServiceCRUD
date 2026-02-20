package com.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Student 
{
	
	@Id
	private Integer id;
	private String name;
	private String dept;
	private String mobile;
	private Long fees;
	

}
