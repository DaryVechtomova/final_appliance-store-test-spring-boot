package com.epam.rd.autocode.assessment.appliances.model;

import java.math.BigDecimal;


import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Appliance {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Name cannot be blank")
	private String name;
	
	@Enumerated(EnumType.STRING)
	private Category category;
	
	@NotBlank(message = "Model cannot be blank")
	private String model;
	
	@ManyToOne
	@JoinColumn(name="manufacturer_id")
	private Manufacturer manufacturer;
	
	@Enumerated(EnumType.STRING)
	private PowerType powerType;
	
	@NotBlank(message = "Characteristic cannot be blank")
	private String characteristic;
	
	@NotBlank(message = "Description cannot be blank")
	private String description;
	
	@Min(value = 0, message = "Power should not be less than 0")
	private Integer power;
	
	@Min(value = 0, message = "Price should not be less than 0")
	private BigDecimal price;

	public Appliance(Long id, @NotBlank(message = "Name cannot be blank") String name, Category category,
			@NotBlank(message = "Model cannot be blank") String model, Manufacturer manufacturer, PowerType powerType,
			@NotBlank(message = "Characteristic cannot be blank") String characteristic,
			@NotBlank(message = "Description cannot be blank") String description,
			@Min(value = 0, message = "Power should not be less than 0") Integer power,
			@Min(value = 0, message = "Price should not be less than 0") BigDecimal price) {
		super();
		this.id = id;
		this.name = name;
		this.category = category;
		this.model = model;
		this.manufacturer = manufacturer;
		this.powerType = powerType;
		this.characteristic = characteristic;
		this.description = description;
		this.power = power;
		this.price = price;
	}

	public Appliance() {}
	
	
}
