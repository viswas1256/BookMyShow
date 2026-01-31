package com.smartLoan;

public class Car_loan extends Loan implements Payable {
	private String car_name;
	public Car_loan(int loan_id,String borrower_name,int amount,String car_name) {
		super(loan_id,borrower_name,amount);
		this.car_name=car_name;
	}
	@Override
	public double calculateEMI() {
		 double emi = getAmount() * 0.08 / 12;
	        System.out.println(" Home Loan EMI: ₹" + emi);
	        return emi;
	}
	@Override
	public void makePayment(double amount) {
        System.out.println("Payment of ₹" + amount + " made for Home Loan.");
	}
}
