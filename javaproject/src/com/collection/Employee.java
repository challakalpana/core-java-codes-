package com.collection;

public class Employee {

	//public static void main(String[] args) {
		int empid;
		String ename;
		double empsal;
		long phone;
		// rigtclick +source+geneteratetostring
		@Override
		public String toString() {
			return "Employee [empid=" + empid + ", "
					          + "ename=" + ename + ", "
						      + "empsal=" + empsal + ","
							  + " phone=" + phone + "]";
		}
		public Employee(int empid,String empName,double empsal,long phone) {
			super();
			
			this.empid=empid;
			this.ename=ename;
			this.empsal=empsal;
			this.phone=phone;

	}

}
