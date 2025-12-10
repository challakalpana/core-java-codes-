package modelpaper;

public class Removeduplicateelements {

	public static void main(String[] args) {
		int [] arr= {1,2,3,4,5,4,3,5,6,7,8};
		int []temp= new int[arr.length-1];
		
		for(int i=0;i<=arr.length-1;i++) {
		boolean found=false;
		for(int j=0;j<=arr.length-1;j++) {
        	if(temp[i]==arr[j]) {
				break;
			}
			else {
				System.out.println(arr[i]);
			}
        //	if(temp[k++]!=arr[i]) {
        	
        	}
			}
		}

	}
