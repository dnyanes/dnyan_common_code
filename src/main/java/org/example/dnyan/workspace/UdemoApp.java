package org.example.dnyan.workspace;

public class UdemoApp {

	private static UdemoApp obj;
	
	private UdemoApp() {
		
	}
	
	public static UdemoApp geInstancet() {
		
		if(obj == null) {
			obj = new UdemoApp();
		}
		
		return obj;
	}
	
	public static void main(String[] args) {
		int[] arr = {4,3,5,8,1,9,2,11,6,15,7};
		int arrLenth = arr.length;
		int large = 0;
		int secondLarge = -1;
		
		
		
		for(int i=0;i<arrLenth;i++) {
			
			if(large < arr[i]) {
				secondLarge = large;
				large = arr[i];				
			}else if(secondLarge < arr[i] && large != arr[i]){
				secondLarge = arr[i];
			}
			
		}
		
		System.out.println("secondLarge : "+secondLarge);
		System.out.println("Large : "+large);
		
	}
	
	

}
