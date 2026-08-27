package com.example.rewards.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.rewards.repository.CustomerRepository;
import com.example.rewards.repository.TransactionRepository;

/**
 * Unit tests for reward point calculation.
 */
class RewardServiceTest {

	private RewardServiceImpl rewardService;

	@BeforeEach
	void setUp() {
		CustomerRepository customerRepository = mock(CustomerRepository.class);
		TransactionRepository transactionRepository = mock(TransactionRepository.class);

		rewardService = new RewardServiceImpl(customerRepository, transactionRepository);
	}

	@Test
	void shouldReturnZeroPointsWhenAmountIsLessThanOrEqualToFifty() {
		assertEquals(0, rewardService.calculateRewardPoints(BigDecimal.valueOf(50)));

		assertEquals(0, rewardService.calculateRewardPoints(BigDecimal.valueOf(25)));
	}

	@Test
	void shouldCalculateOnePointForEveryDollarBetweenFiftyAndOneHundred() {
		assertEquals(10, rewardService.calculateRewardPoints(BigDecimal.valueOf(60)));

		assertEquals(50, rewardService.calculateRewardPoints(BigDecimal.valueOf(100)));
	}

	@Test
	void shouldCalculateTwoPointsForEveryDollarAboveOneHundred() {
		assertEquals(90, rewardService.calculateRewardPoints(BigDecimal.valueOf(120)));

		assertEquals(150, rewardService.calculateRewardPoints(BigDecimal.valueOf(150)));
	}

	@Test
	void shouldHandleDecimalTransactionAmounts() {
		assertEquals(90, rewardService.calculateRewardPoints(BigDecimal.valueOf(120.99)));
	}

	@Test
	void shouldRejectNullAmount() {
		assertThrows(IllegalArgumentException.class, () -> rewardService.calculateRewardPoints(null));
	}

	@Test
	void shouldRejectNegativeAmount() {
		assertThrows(IllegalArgumentException.class,
				() -> rewardService.calculateRewardPoints(BigDecimal.valueOf(-10)));
	}

	@Test
	void shouldRejectZeroAmount() {
		assertThrows(IllegalArgumentException.class, () -> rewardService.calculateRewardPoints(BigDecimal.ZERO));
	}
}