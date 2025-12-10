package com.Interface;

public class CreditCard implements PaymentProcess {

	@Override
	public int validation(int num) {
		System.out.println("credit card number:"+num);
		return num;
	}
	@Override
	public void payment() {
		System.out.println("credit payment process:500");
		
	}

	

}
