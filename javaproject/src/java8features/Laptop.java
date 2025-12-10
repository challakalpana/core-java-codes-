package java8features;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Laptop {
 class Testj8demo8 {

	public static void main(String[] args) {
		Laptop l3= Laptop("Hp","pavilion i5",700000.0,"poiuy");
		Laptop l4= Laptop("Hp","pavilion i5",700000.0,";lkjh");
		Laptop l1= Laptop("Hp","pavilion i5",700000.0,"lkj");
		Laptop l2= Laptop("Hp","pavilion i5",700000.0,"poiuytg");
		
		
		List<Laptop>l5   =new ArrayList<Laptop>();
		l1.add(l3);
		l1.add(l4);
		//l1.add(l1);
		l1.add(l2);
		
//		Comparator<Laptop>c= new Comparator<Laptop>() {
//			@Override
//			public int compare(Laptop o1,Laptop o2) {
//				if(o1.price < o2.price) {
//					return -1;
//				}else if(o1.price > o2.price) {
//					return 1;
//			}else {
//				return 0;  
//			}
//			}
//			
//		};
		Comparator<Laptop> c=(o1,o2) -> (o1.price < o2.price) ? 1 : (o1.price > o2.price) ? -1 : 0;
		
		Collections.sort(l1,c);
		for(Laptop l:l1) {
			System.out.println(l);
		}
		

	}

	private static Laptop Laptop(String string, String string2, double d, String string3) {
		// TODO Auto-generated method stub
		return null;
	}

}
