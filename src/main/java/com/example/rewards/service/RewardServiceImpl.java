package com.example.rewards.service;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.rewards.dto.CustomerRewardsResponse;
import com.example.rewards.dto.MonthlyReward;
import com.example.rewards.entity.Customer;
import com.example.rewards.entity.Transaction;
import com.example.rewards.exception.ResourceNotFoundException;
import com.example.rewards.repository.CustomerRepository;
import com.example.rewards.repository.TransactionRepository;

/**
 * Implements reward point calculation and customer reward retrieval.
 */
@Service
@Transactional(readOnly = true)
public class RewardServiceImpl implements RewardService {

	private static final BigDecimal FIFTY_DOLLARS = BigDecimal.valueOf(50);
	private static final BigDecimal ONE_HUNDRED_DOLLARS = BigDecimal.valueOf(100);
	private static final int POINTS_PER_DOLLAR_ABOVE_FIFTY = 1;
	private static final int POINTS_PER_DOLLAR_ABOVE_ONE_HUNDRED = 2;

	private final CustomerRepository customerRepository;
	private final TransactionRepository transactionRepository;

	/**
	 * Creates the reward service.
	 *
	 * @param customerRepository    customer repository
	 * @param transactionRepository transaction repository
	 */
	public RewardServiceImpl(CustomerRepository customerRepository, TransactionRepository transactionRepository) {
		this.customerRepository = customerRepository;
		this.transactionRepository = transactionRepository;
	}

	/**
	 * Returns reward summaries for all customers.
	 *
	 * @return list of customer reward summaries
	 */
	@Override
	public List<CustomerRewardsResponse> getAllCustomerRewards() {
		List<Customer> customers = customerRepository.findAll();

		return customers.stream().map(this::buildCustomerRewardsResponse).toList();
	}

	/**
	 * Returns the reward summary for a specific customer.
	 *
	 * @param customerId customer identifier
	 * @return customer reward summary
	 */
	@Override
	public CustomerRewardsResponse getCustomerRewards(Long customerId) {
		validateCustomerId(customerId);

		Customer customer = customerRepository.findById(customerId)
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + customerId));

		return buildCustomerRewardsResponse(customer);
	}

	/**
	 * Builds the reward response for a customer.
	 *
	 * @param customer customer
	 * @return customer reward response
	 */
	private CustomerRewardsResponse buildCustomerRewardsResponse(Customer customer) {
		List<Transaction> transactions = transactionRepository
				.findByCustomerIdOrderByTransactionDateAsc(customer.getId());

		Map<YearMonth, Integer> monthlyPoints = new LinkedHashMap<>();

		for (Transaction transaction : transactions) {
			YearMonth yearMonth = YearMonth.from(transaction.getTransactionDate());

			int points = calculateRewardPoints(transaction.getAmount());

			monthlyPoints.merge(yearMonth, points, Integer::sum);
		}

		List<MonthlyReward> monthlyRewards = new ArrayList<>();
		int totalRewards = 0;

		for (Map.Entry<YearMonth, Integer> entry : monthlyPoints.entrySet()) {
			monthlyRewards.add(new MonthlyReward(entry.getKey().toString(), entry.getValue()));

			totalRewards += entry.getValue();
		}

		return new CustomerRewardsResponse(customer.getId(), customer.getName(), monthlyRewards, totalRewards);
	}

	/**
	 * Calculates reward points for a single transaction.
	 *
	 * Rules: - $50 or less earns zero points. - Amount between $50 and $100 earns
	 * one point per dollar above $50. - Amount above $100 earns 50 points for the
	 * first $50 above $50, plus two points per dollar above $100.
	 *
	 * @param amount transaction amount
	 * @return reward points
	 */
	int calculateRewardPoints(BigDecimal amount) {
		validateAmount(amount);

		if (amount.compareTo(FIFTY_DOLLARS) <= 0) {
			return 0;
		}

		if (amount.compareTo(ONE_HUNDRED_DOLLARS) <= 0) {
			return amount.subtract(FIFTY_DOLLARS).intValue();
		}

		return FIFTY_DOLLARS.intValue() + amount.subtract(ONE_HUNDRED_DOLLARS)
				.multiply(BigDecimal.valueOf(POINTS_PER_DOLLAR_ABOVE_ONE_HUNDRED)).intValue();
	}

	/**
	 * Validates a transaction amount.
	 *
	 * @param amount transaction amount
	 */
	private void validateAmount(BigDecimal amount) {
		if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException("Transaction amount must be greater than zero");
		}
	}

	/**
	 * Validates a customer identifier.
	 *
	 * @param customerId customer identifier
	 */
	private void validateCustomerId(Long customerId) {
		if (customerId == null || customerId <= 0) {
			throw new IllegalArgumentException("Customer id must be greater than zero");
		}
	}
}