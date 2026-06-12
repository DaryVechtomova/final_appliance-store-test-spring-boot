package com.epam.rd.autocode.assessment.appliances.model;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity 
@Getter @NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Orders {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="employee_id")
	private Employee employee;
	
	@ManyToOne
	@JoinColumn(name="client_id")
	private Client client;
	
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name="order_id")
	private Set<OrderRow> orderRowSet;
	
	private Boolean approved;
	
	
	public Orders(Long id, Employee employee, Client client, Set<OrderRow> orderRowSet, Boolean approved) {
		super();
		this.id = id;
		this.employee = employee;
		this.client = client;
		this.orderRowSet = orderRowSet;
		this.approved = approved;
	}


	public Orders() { }


	public void approve() {
		this.approved = true;
	}
}
