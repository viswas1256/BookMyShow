package com.smartLoan;

public class Home_loan extends Loan implements Payable {
	private double home_value;
	public Home_loan(int loan_id,String borrower_name,int amount,double home_value) {
		super(loan_id,borrower_name,amount);
		this.home_value=home_value;
	}
	public double calculateEMI() {
		 double emi = getAmount() * 0.06 / 12;
	        System.out.println(" Home Loan EMI: ₹" + emi);
	        return emi;
	}
	public void makePayment(double amount) {
        System.out.println("Payment of ₹" + amount + " made for Home Loan.");
	}
}
