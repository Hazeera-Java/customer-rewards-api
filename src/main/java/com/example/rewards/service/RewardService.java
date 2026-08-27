package com.example.rewards.service;

import java.util.List;

import com.example.rewards.dto.CustomerRewardsResponse;

/**
 * Defines operations for calculating customer reward points.
 */
public interface RewardService {

	/**
	 * Calculates reward points for every customer.
	 *
	 * @return reward summaries for all customers
	 */
	List<CustomerRewardsResponse> getAllCustomerRewards();

	/**
	 * Calculates reward points for a specific customer.
	 *
	 * @param customerId customer identifier
	 * @return reward summary for the customer
	 * @throws com.example.rewards.exception.ResourceNotFoundException if the
	 *                                                                 customer does
	 *                                                                 not exist
	 */
	CustomerRewardsResponse getCustomerRewards(Long customerId);
}