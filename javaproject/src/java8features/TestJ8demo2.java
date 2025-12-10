package java8features;

interface TestIn2{
	void method(int a);
}

public class TestJ8demo2 implements TestIn2 {

	public static void main(String[] args) {
		TestIn2 t2=(int a)->{
			System.out.println(a*a*a);
			
		};
//		TestIn2 t2=(a)->{
//			System.out.println(a*a*a);
			
	//	};
//		TestIn2 t2=( a)->
//			System.out.println(a*a*a);
//			
//		
	
	t2.method(9);
	}

	@Override
	public void method(int a) {
		// TODO Auto-generated method stub
		
	}

}
