package com.example.rewards.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

/**
 * Represents a customer enrolled in the retailer rewards program.
 */
@Entity
@Table(name = "customers")
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "Customer name must not be blank")
	@Column(nullable = false)
	private String name;

	/**
	 * Default constructor required by JPA.
	 */
	public Customer() {
	}

	/**
	 * Creates a customer with the supplied name.
	 *
	 * @param name customer name
	 */
	public Customer(String name) {
		this.name = name;
	}

	/**
	 * Returns the customer identifier.
	 *
	 * @return customer identifier
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Sets the customer identifier.
	 *
	 * @param id customer identifier
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Returns the customer name.
	 *
	 * @return customer name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the customer name.
	 *
	 * @param name customer name
	 */
	public void setName(String name) {
		this.name = name;
	}
}