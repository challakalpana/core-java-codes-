package com.collection;

import java.util.ArrayList;
import java.util.List;

public class TestEmployee {

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println("Representing list imn employees");
		Employee emp1= new Employee(45,"abhishek",30000000,99999999999l);
		Employee emp2= new Employee(72,"tilak",60000000,999876549999l);
		Employee emp3= new Employee(18,"rohit",40000000,998765999999l);
		Employee emp4= new Employee(4,"dhoni",30000000,999999987659l);
		Employee emp5= new Employee(63,"sky",79000000,99999909876l);
		Employee emp6= new Employee(33,"Hardik",89000000,99876509876l);
		
		List<Employee>empList=new ArrayList<>();
		empList.add(emp1);
		empList.add(emp2);
		empList.add(emp3);
		empList.add(emp4);
		empList.add(emp5);
		System.out.println(empList);
		
		for(Employee emp:empList) {
			System.out.println(empList);
		}
		

	}

}
