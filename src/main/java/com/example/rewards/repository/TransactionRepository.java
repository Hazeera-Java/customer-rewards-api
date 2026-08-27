package com.example.rewards.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.rewards.entity.Transaction;

/**
 * Repository for accessing customer transaction data.
 */
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

	/**
	 * Finds all transactions belonging to a customer.
	 *
	 * @param customerId customer identifier
	 * @return transactions for the specified customer
	 */
	List<Transaction> findByCustomerIdOrderByTransactionDateAsc(Long customerId);
}