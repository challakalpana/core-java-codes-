package modelpaper;

public class Combinationnumbers8 {

	public static void main(String[] args) {
		int []arr= {1,2,3,4,2,3,5,6,7};
		int com=8;
		
	for(int i=0;i<arr.length-1;i++) {
		if(arr[i]<com) {
			for(int j=arr[i]+1;j<arr.length;j++) {
				if(com==arr[i]+arr[j]) {
					System.out.println(arr[i]+" "+arr[j]);
					
				}
				
			}
		}
	}
		

	}

}
