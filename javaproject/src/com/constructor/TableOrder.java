package com.constructor;

public class TableOrder {
	int tableNumber;
	int totalItems;
	int TotalBill;

	public TableOrder(int tableNumber) {
		this.tableNumber = tableNumber;
	}

	public void addOrder(int items, double costPerItem) {
		this.totalItems += items;
		this.TotalBill += items * costPerItem;
	}

	public void applyServiceCharge(double serviceChargePercentage) {
		this.TotalBill += (this.TotalBill * serviceChargePercentage / 100);
	}

	public void printBill() {
		System.out.println("Table Number: " + this.tableNumber);
		System.out.println("Total Items: " + this.totalItems);
		System.out.println("Total Bill: " + this.TotalBill);
	}

	public static void main(String[] args) {
		TableOrder order = new TableOrder(5);
		order.addOrder(3, 300.0);
		order.addOrder(2, 150.0);
		order.applyServiceCharge(5.0);
		order.printBill();

	}

}
