package com.logicalstatement.loops;

public class IfTest1 {
	private int num;
	public IfTest1(int num) {
		this.num=num;
	}
	public String checkEvenOrOdd() {
		return (num % 2 ==0) ? "even" :"odd";
	}

	public static void main(String[] args) {
		IfTest1  checker = new IfTest1(19);
		System.out.println("number is:"+checker.checkEvenOrOdd());
		
		checker = new IfTest1(11);
		System.out.println("number is:"+checker.checkEvenOrOdd());
	}

}
