package com.example.rewards.dto;

/**
 * Represents reward points earned by a customer during a particular month.
 */
public class MonthlyReward {

	private String month;
	private int points;

	/**
	 * Creates a monthly reward response.
	 *
	 * @param month  month in YYYY-MM format
	 * @param points reward points earned during the month
	 */
	public MonthlyReward(String month, int points) {
		this.month = month;
		this.points = points;
	}

	/**
	 * Returns the month.
	 *
	 * @return month
	 */
	public String getMonth() {
		return month;
	}

	/**
	 * Returns the reward points.
	 *
	 * @return reward points
	 */
	public int getPoints() {
		return points;
	}
}