package com.smartLoan;

public class Personal_loan extends Loan implements Payable {
	private boolean islate;
	
	public Personal_loan(int loan_id,String borrower_name,int amount,boolean islate) {
		super(loan_id,borrower_name,amount);
		this.islate=islate;
	}
	@Override
	public double calculateEMI() {
		 double emi = getAmount() * 0.1 / 12;
	        System.out.println(" Home Loan EMI: ₹" + emi);
	        return emi;
	}
	@Override
	public void makePayment(double amount) {
		if(islate) {
			double penalty=amount*0.02;
			System.out.println("penalty for late payment is : "+penalty);
		}
		else {
        System.out.println("Payment of ₹" + amount + " made for Home Loan.");
	}
	}
}
