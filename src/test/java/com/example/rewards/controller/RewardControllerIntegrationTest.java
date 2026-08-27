package com.example.rewards.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Integration tests for the reward REST API.
 */
@SpringBootTest
@AutoConfigureMockMvc
class RewardControllerIntegrationTest {

	@Autowired
	private MockMvc mockMvc;

	/**
	 * Verifies that reward information is returned for a valid customer.
	 *
	 * @throws Exception if the mock HTTP request fails
	 */
	@Test
	void shouldReturnRewardsForCustomer() throws Exception {
		mockMvc.perform(get("/api/rewards/1")).andExpect(status().isOk()).andExpect(jsonPath("$.customerId").value(1))
				.andExpect(jsonPath("$.customerName").value("Alice Johnson"))
				.andExpect(jsonPath("$.monthlyRewards").isArray()).andExpect(jsonPath("$.totalRewards").value(515));
	}

	/**
	 * Verifies that rewards can be retrieved for all customers.
	 *
	 * @throws Exception if the mock HTTP request fails
	 */
	@Test
	void shouldReturnRewardsForAllCustomers() throws Exception {
		mockMvc.perform(get("/api/rewards")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(4));
	}

	/**
	 * Verifies that requesting an unknown customer returns HTTP 404.
	 *
	 * @throws Exception if the mock HTTP request fails
	 */
	@Test
	void shouldReturnNotFoundForUnknownCustomer() throws Exception {
		mockMvc.perform(get("/api/rewards/999")).andExpect(status().isNotFound())
				.andExpect(jsonPath("$.status").value(404));
	}

	/**
	 * Verifies that an invalid customer ID returns HTTP 400.
	 *
	 * @throws Exception if the mock HTTP request fails
	 */
	@Test
	void shouldReturnBadRequestForInvalidCustomerId() throws Exception {
		mockMvc.perform(get("/api/rewards/0")).andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.status").value(400));
	}
}