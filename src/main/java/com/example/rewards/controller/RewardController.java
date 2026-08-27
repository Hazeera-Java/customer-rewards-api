package com.example.rewards.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.rewards.dto.CustomerRewardsResponse;
import com.example.rewards.service.RewardService;

/**
 * REST controller for customer reward information.
 */
@RestController
@RequestMapping("/api/rewards")
public class RewardController {

	private final RewardService rewardService;

	/**
	 * Creates the reward controller.
	 *
	 * @param rewardService reward service
	 */
	public RewardController(RewardService rewardService) {
		this.rewardService = rewardService;
	}

	/**
	 * Returns reward information for all customers.
	 *
	 * @return reward summaries for all customers
	 */
	@GetMapping
	public ResponseEntity<List<CustomerRewardsResponse>> getAllCustomerRewards() {
		return ResponseEntity.ok(rewardService.getAllCustomerRewards());
	}

	/**
	 * Returns reward information for a specific customer.
	 *
	 * @param customerId customer identifier
	 * @return reward summary for the requested customer
	 */
	@GetMapping("/{customerId}")
	public ResponseEntity<CustomerRewardsResponse> getCustomerRewards(@PathVariable Long customerId) {

		return ResponseEntity.ok(rewardService.getCustomerRewards(customerId));
	}
}