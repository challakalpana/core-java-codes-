package modelpaper;

public class Majaorityelementinlist {

	public static void main(String[] args) {
		int list[]= {3,3,4,2,3,3,5};
		int can=list[0],count=1;
		
		for(int i=0;i<=list.length-1;i++) {
			
		if(list[i]==can) {
				count++;
			}
			else {
				count--;
				if(count==0) {
					can=list[i];
					count=1;
				}
				System.out.println(can);
		}
		
		}
	}
}



