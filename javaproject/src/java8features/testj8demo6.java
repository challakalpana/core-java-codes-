package java8features;
	
public class testj8demo6 {

	public static void main(String [] args) {
		System.out.println("ain method started");
		
		Runnable r=()-> {
				System.out.println("run method started");
				for(int i=1;i<=20;i++) {
					System.out.println("run :"+i);
				}
		};

		Runnable r1=()-> {
				System.out.println("run method started");
				for(int i=1;i<=20;i++) {
					System.out.println("run :"+i);
				}
		};
		
		Thread t= new Thread(r);
		t.start();
		
		Thread t1= new Thread(r);
		t1.start();
		 
		for(int i=1;i<=20;i++) {
			System.out.println("main :"+i);
		}
	}

}




