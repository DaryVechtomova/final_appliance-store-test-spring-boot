package com.epam.rd.autocode.assessment.appliances.model;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
public class Client extends User{
	@NotBlank(message = "Card cannot be blank")
	private String card;

	public Client(Long id, String name, String email, String password, @NotBlank(message = "Card cannot be blank") String card) {
		super(id, name, email, password);
		this.card = card;
	}

	public Client() { }
	
}
