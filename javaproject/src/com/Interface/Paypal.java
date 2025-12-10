package com.Interface;

public class Paypal implements PaymentProcess{


	@Override
	public void payment() {
		System.out.println("pay pala amount:");
		
	}

	@Override
	public int validation(int num) {
		System.out.println("");
		
		return num;
	}

		
	}


