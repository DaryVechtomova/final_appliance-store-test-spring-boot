package com.epam.rd.autocode.assessment.appliances.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

//@Entity
@MappedSuperclass
@Getter 
//@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Name cannot be blank")
	private String name;
	
	@Email
	@NotBlank(message = "Email cannot be blank")
	private String email;
	
	@NotBlank(message = "Password cannot be blank")
	private String password;

	public User(Long id, @NotBlank(message = "Name cannot be blank") String name,
			@Email @NotBlank(message = "Email cannot be blank") String email,
			@NotBlank(message = "Password cannot be blank") String password) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
	}
	
	public User() { }
	
}
