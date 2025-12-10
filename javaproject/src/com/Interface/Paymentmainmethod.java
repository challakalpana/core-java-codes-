package com.Interface;

public class Paymentmainmethod {

	public static void main(String[] args) {
		PaymentProcess a = new CreditCard();
           a.validation(357819843);
           a.payment();
           
           PaymentProcess b = new Upi();
           b.validation(123456788);
           b.payment();
           
	}

	
}
