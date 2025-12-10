package com.collection;

import java.util.ArrayList;
import java.util.List;

public class ArrayListreplaceprimenumber {

	public static void main(String[] args) {
		List<Integer> li=new ArrayList<>();
		li.add(34);
		li.add(6);
		li.add(3);
		li.add(7);
		li.add(2);
		li.add(11);
		li.add(9);
		li.add(10);
		System.out.println(li);
		for (int i = 0; i <= li.size(); i++) {
			if (checkPrime(i)) {
				System.out.print(i + " ");
			}
		}
		
	}
	static boolean checkPrime(int li) {
		boolean status = true;
		if (li<=1) {
			return false;
		}
		for (int i = 2; i <= Math.sqrt(li); i++) {
			if (li % i == 0) {
				status = false;
				break;
			}
		}
		return status;
	}
}

