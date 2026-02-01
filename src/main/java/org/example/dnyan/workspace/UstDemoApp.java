package org.example.dnyan.workspace;

public class UstDemoApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] numbers = {1,10,20,30,40,50};
		
		int myNumber = 19;
		
		int distance = Math.abs(numbers[0] - myNumber);
		int idx = 0;
		for(int c = 1; c < numbers.length; c++){
		    int cdistance = Math.abs(numbers[c] - myNumber);
		    System.out.println("got distance : "+cdistance);
		    if(cdistance < distance){
		        idx = c;
		        distance = cdistance;
		    }
		}
		int theNumber = numbers[idx];
		
		System.out.println("the number is :"+theNumber);
		
	}

}
