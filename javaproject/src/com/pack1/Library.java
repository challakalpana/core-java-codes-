package com.pack1;

public class Library {
	private String name;
	private String authorname;
	private int price;
	private int days;
	
	public static void main(String[] args) {
		Library l = new Library();
		l.book1();
		l.book2();
		l.book3();	
		//System.out.println(l.book1+l.book2+l.book3);
		}
	private void book1() {
		String name="sandy";
		String author="abcd";
		int price=199;
		int days = 289;
		System.out.println("book1:"+(price*days));
		
	}
	private void book2() {
		String name="sandy";
		String author="ertyu";
		int price=199;
		int days = 286;	
		System.out.println("book1:"+(price*days));
		//int nonvegItemstoalprice = (biriyaniprice+chickenprice+fishprice);	
		//System.out.println("nonveg Total bill:"+nonvegItemstoalprice);
	}
	public void book3() {
		String name="sandy";
		String author="ertu";
		int price=189;
		int days = 26;	
		System.out.println("book1:"+(price*days));
	}
		
	}




	
	/*
package com.pack1;
public class Library {
    private String name;
    private String author;
    private double price;
    private int days;
    private double totalBill;

    public void book(String name, String author, double price, int days) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.days = days;
        this.totalBill = price * days;
    }

    public double bill() {
        System.out.println("Book Name: " + name);
        System.out.println("Author: " + author);
        System.out.println("Rental Price per Day: $" + price);
        System.out.println("Number of Days: " + days);
        System.out.println("Total Bill: $" + totalBill);
        System.out.println();
        return totalBill;
    }

    public static void main(String[] args) {
        Library book1 = new Library();
        book1.book("Java Programming", "John Smith", 2.50, 5);

        Library book2 = new Library();
        book2.book("Python Programming", "Jane Doe", 3.00, 7);

        Library book3 = new Library();
        book3.book("Data Structures", "Bob Johnson", 2.00, 10);
        
      double grandTotal = 0;
        grandTotal += book1.bill();
        grandTotal += book2.bill();
        grandTotal += book3.bill();
        System.out.println("Grand Total: $" + grandTotal);
    }
}

package com.pack1;
class Library {
    String name;
    String author;
    double price;
    int days;
    double totalBill;

    void book(String name, String author, double price, int days) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.days = days;
        this.totalBill = price * days;
    }

    double bill() {
        System.out.println("Book Name: " + name);
        System.out.println("Author: " + author);
        System.out.println("Price per Day: $" + price);
        System.out.println("Days Borrowed: " + days);
        System.out.println("Total Bill: $" + totalBill);
        System.out.println();
        return totalBill;
    }

    public static void main(String[] args) {
        Library book1 = new Library();
        book1.book("Java Programming", "John Smith", 2.50, 5);

        Library book2 = new Library();
        book2.book("Python Programming", "Jane Doe", 3.00, 7);

    }
}*/


