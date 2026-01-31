package com.dasara_loops;

class one {
	void display(long cardnumber, int amount) {
		int cashback;
		if (amount <= 5000) {
			System.out.println("processing the payment");
		} else {
			cashback = amount * 2 / 100;
			System.out.println("insufficient credit limit and cashback applied" + cashback);
		}
	}

	void display(String upi) {
		int amount = 500;
		if (upi.contains("@upi")) {
			amount -= 50;
			System.out.println("final amount : " + amount);
		} else {
			System.out.println("discount not applied " + amount);
		}

	}

	void display(int amount) {
		if (amount > 1000) {
			System.out.println("eligible for cashback coupon 100");

		} else {
			System.out.println("payment received in cash");
		}
	}

	public static void main(String[] args) {
		one t = new one();
		t.display(51212454154645454l, 4000);
		t.display("354556565656545@upi");
		t.display(2000);
	}
}