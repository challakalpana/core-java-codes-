package java8features;

interface testIn5{
	int mul(int n);
	default void method2() {
		System.out.println("method 1 called");
		
	}
	default void method3() {
		System.out.println("method 2called");
		
	}
	static void method4() {
		System.out.println("method 3 called");
		
	}
	
	
}
public class Testj8demo5 {

	public static void main(String[] args) {
		testIn5 t5=(n) -> n*n;
		System.out.println(t5.mul(10));
		t5.method3();
		t5.method2();
	
		

	}

}
