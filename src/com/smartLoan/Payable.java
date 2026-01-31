package com.smartLoan;

public interface Payable {
	void makePayment(double amount);

	default void reward_points(double totalpayment) {
		if (totalpayment > 50000) {
			System.out.println("Bonus Reward: 500 Points for paying over ₹50,000!");
		} else {
			System.out.println("⭐ Reward Points: 100 Points for timely payment!");
		}
	}
}
