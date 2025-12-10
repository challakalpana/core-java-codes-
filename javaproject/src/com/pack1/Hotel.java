package com.pack1;
public class Hotel {
	public int desserts;
	public int vegItems;
	public int nonvegItems;
	//+public int totalbill=vegItems+nonvegItems;

	public static void main(String[] args) {	
		Hotel k = new Hotel();
		k.vegItems();
		k.nonvegItems();
		k.desserts();
	//	k.totalbill();
		
	}
		public void vegItems() {
			int dalriceprice=100;
			int pulihoraprice=129;
			int curdprice=290;
			int vegtotalprice = 100+129+290;		
		System.out.println("veg Total bill:"+vegtotalprice);	
		}
		
		public void nonvegItems() {
			int biriyaniprice=100;
			int chickenprice=229;
			int fishprice=290;
			int nonvegItemstoalprice = (biriyaniprice+chickenprice+fishprice);	
			System.out.println("nonveg Total bill:"+nonvegItemstoalprice);
		}
		public void desserts() {
	    	int friutprice=199;
	    	int juiceprice=499;
	    	int adg=189;
	    int	dessertstotalprice=friutprice+juiceprice+adg;
	    System.out.println("desert Total bill:"+dessertstotalprice);
	    
		}
		/*
		public void totalbill() {
		//	int totalbill=dessertstotalprice+nonvegItemstoalprice;
			
			System.out.println("total bill:"+totalbill);
		}*/
		
}
