package com.pack1;

public class Account {
	
	String accountaddressname;
	int balance;
	static long accountnumber= 62310100128862L;
	{
		accountnumber++;
		System.out.println("accountnumber:"+accountnumber);
		
	}
	
	public static void main(String[] args) {
		Account s = new Account();
		s.accountaddressname="tpkm";
		s.balance=300000;
		System.out.println("accountaddressname:"+s.accountaddressname);
		System.out.println("balance:"+s.balance);
		Account k = new Account();
		k.accountaddressname="mrk";
		k.balance=400000;
		System.out.println("accountaddressname:"+k.accountaddressname);
		System.out.println("balance:"+k.balance);
		Account t = new Account();
		t.accountaddressname="vin";
		t.balance=500000;
		System.out.println("accountaddressname:"+t.accountaddressname);
		System.out.println("balance:"+t.balance);
		
		// TODO Auto-generated method stub

	}

}
