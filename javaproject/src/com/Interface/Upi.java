package com.Interface;

public class Upi implements PaymentProcess{

	
	@Override
	public void payment() {
		
	}

	@Override
	public int validation(int num) {
		System.out.println("upi number:"+num);
		return num;
	}

}
