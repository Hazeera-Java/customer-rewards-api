package com.example.rewards.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

/**
 * Represents a purchase transaction made by a customer.
 */
@Entity
@Table(name = "customer_transactions")
public class Transaction {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull(message = "Transaction amount must not be null")
	@DecimalMin(value = "0.01", message = "Transaction amount must be greater than zero")
	@Column(nullable = false, precision = 10, scale = 2)
	private BigDecimal amount;

	@NotNull(message = "Transaction date must not be null")
	@Column(name = "transaction_date", nullable = false)
	private LocalDate transactionDate;

	@NotNull(message = "Customer must not be null")
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "customer_id", nullable = false)
	private Customer customer;

	/**
	 * Default constructor required by JPA.
	 */
	public Transaction() {
	}

	/**
	 * Creates a transaction.
	 *
	 * @param amount          transaction amount
	 * @param transactionDate transaction date
	 * @param customer        customer who made the transaction
	 */
	public Transaction(BigDecimal amount, LocalDate transactionDate, Customer customer) {
		this.amount = amount;
		this.transactionDate = transactionDate;
		this.customer = customer;
	}

	/**
	 * Returns the transaction identifier.
	 *
	 * @return transaction identifier
	 */
	public Long getId() {
		return id;
	}

	/**
	 * Sets the transaction identifier.
	 *
	 * @param id transaction identifier
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * Returns the transaction amount.
	 *
	 * @return transaction amount
	 */
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * Sets the transaction amount.
	 *
	 * @param amount transaction amount
	 */
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	/**
	 * Returns the transaction date.
	 *
	 * @return transaction date
	 */
	public LocalDate getTransactionDate() {
		return transactionDate;
	}

	/**
	 * Sets the transaction date.
	 *
	 * @param transactionDate transaction date
	 */
	public void setTransactionDate(LocalDate transactionDate) {
		this.transactionDate = transactionDate;
	}

	/**
	 * Returns the customer associated with this transaction.
	 *
	 * @return customer
	 */
	public Customer getCustomer() {
		return customer;
	}

	/**
	 * Sets the customer associated with this transaction.
	 *
	 * @param customer customer
	 */
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
}