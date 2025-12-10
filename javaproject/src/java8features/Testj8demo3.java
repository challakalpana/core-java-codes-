package java8features;

interface testIn3{
	String hello(String a,String b);
}
public class Testj8demo3 {

	public static void main(String[] args) {
		
		testIn3 t4=(s1,s2)->{
		
			System.out.println(s1);
			System.out.println(s2);
			return 	s1.concat(s2);
		};
		System.out.println(t4.hello("java is", "simple"));

	}

}
