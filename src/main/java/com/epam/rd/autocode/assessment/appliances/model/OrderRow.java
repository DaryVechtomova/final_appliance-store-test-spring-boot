package com.epam.rd.autocode.assessment.appliances.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OrderRow {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "appliance_id")
	private Appliance appliance;
	
	@Min(value = 1, message = "Quantity must be at least 1")
	private Long number;
	
	@Positive
	private BigDecimal amount;

	public OrderRow(Long id, Appliance appliance, @Min(value = 1, message = "Quantity must be at least 1") Long number,
			@Positive BigDecimal amount) {
		super();
		this.id = id;
		this.appliance = appliance;
		this.number = number;
		this.amount = amount;
	}
	
	public OrderRow() {}
	
}
