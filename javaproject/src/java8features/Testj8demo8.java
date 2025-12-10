package java8features;

public class Testj8demo8 {
	public static void main(String[] args) {
		

	Runnable r= ()-> {
	
		for (int i=0;i<10;i++) {
			System.out.println("run method started"+i);
		}
	}
	public void hello() {
		System.out.println("hello");
	}
	
};
Thread m1= new Thread(r);

m1.start();
	
	for(int i=0;i<10;i++) {
		System.out.println("main method started:"+i); 
	}

}
}