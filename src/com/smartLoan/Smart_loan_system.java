package com.smartLoan;

public class Smart_loan_system {

	public static void main(String[] args) {
		System.out.println("===== 🏦 Smart Loan Payment System =====");

		Home_loan home = new Home_loan(1122, "Ravi", 300000, 4500000);
		Car_loan car = new Car_loan(6688, "Anita", 200000, "Hyundai i20");
		Personal_loan personal = new Personal_loan(5588, "Vikas", 80000, false);
		System.out.println("--------------------------");

		System.out.println("Home loan details : ");
		home.show_loan_details();
		double hemi = home.calculateEMI();
		home.makePayment(hemi);
		
		home.reward_points(hemi);
		System.out.println("--------------------------");


		System.out.println("Car loan details : ");
		car.show_loan_details();
		double cemi = car.calculateEMI();
		car.makePayment(cemi);
		car.reward_points(cemi);
		System.out.println("--------------------------");

		System.out.println("Home loan deatails : ");
		personal.show_loan_details();
		double pemi = home.calculateEMI();
		personal.makePayment(pemi);
		personal.reward_points(pemi);

	}

}
