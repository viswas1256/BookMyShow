package com.atm;

public class SettersGetters {
	int depositeAmount;
	int withDrawAmount;
	
	SettersGetters(){
		
	}
	SettersGetters(int deposite,int withdraw){
		this.depositeAmount=deposite;
		this.withDrawAmount=withdraw;
	}
	public int getDepositeAmount() {
		return depositeAmount;
	}
	public void setDepositeAmount(int depositeAmount) {
		this.depositeAmount = depositeAmount;
	}
	public int getWithDrawAmount() {
		return withDrawAmount;
	}
	public void setWithDrawAmount(int withDrawAmount) {
		this.withDrawAmount = withDrawAmount;
	}
}
