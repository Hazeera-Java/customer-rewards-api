package com.example.rewards.dto;

import java.util.List;

/**
 * Represents the complete reward summary for a customer.
 */
public class CustomerRewardsResponse {

	private Long customerId;
	private String customerName;
	private List<MonthlyReward> monthlyRewards;
	private int totalRewards;

	/**
	 * Creates a customer reward response.
	 *
	 * @param customerId     customer identifier
	 * @param customerName   customer name
	 * @param monthlyRewards monthly reward details
	 * @param totalRewards   total reward points
	 */
	public CustomerRewardsResponse(Long customerId, String customerName, List<MonthlyReward> monthlyRewards,
			int totalRewards) {
		this.customerId = customerId;
		this.customerName = customerName;
		this.monthlyRewards = monthlyRewards;
		this.totalRewards = totalRewards;
	}

	/**
	 * Returns the customer identifier.
	 *
	 * @return customer identifier
	 */
	public Long getCustomerId() {
		return customerId;
	}

	/**
	 * Returns the customer name.
	 *
	 * @return customer name
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * Returns monthly rewards.
	 *
	 * @return monthly rewards
	 */
	public List<MonthlyReward> getMonthlyRewards() {
		return monthlyRewards;
	}

	/**
	 * Returns total reward points.
	 *
	 * @return total reward points
	 */
	public int getTotalRewards() {
		return totalRewards;
	}
}