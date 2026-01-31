package com.smartLoan;

abstract class Loan {
	private int loan_id;
	
	private String borrower_name;
	private int amount;
	
	public Loan(int loan_id,String borrower_name,int amount) {
		this.loan_id=loan_id;
		this.borrower_name=borrower_name;
		this.amount=amount;
	}
	public int getLoanid() {
		return loan_id;
	}
	public String getBorrower_name() {
		return borrower_name;
		
	}
	public int getAmount() {
		return amount;
	}
	
	public abstract double calculateEMI();
	
	public void show_loan_details() {
		System.out.println("loan id is : "+this.loan_id);
		System.out.println("borrower name is :"+borrower_name);
		System.out.println("amount is :"+this.amount);
	}
	

}
