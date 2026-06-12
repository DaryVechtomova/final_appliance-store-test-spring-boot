package com.epam.rd.autocode.assessment.appliances.model;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
public class Employee extends User{
	@NotBlank(message = "Department cannot be blank")
	private String department;

	public Employee(Long id, String name, String email, String password, @NotBlank(message = "Department cannot be blank") String department) {
		super(id, name, email, password);
		this.department = department;
	}

	public Employee() { }
	
	
}
