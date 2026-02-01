package org.example.dnyan.workspace;

public class EDemoApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = { 4, 3, 7, 1, 8 };

		int length = arr.length;
		int max = arr[0];
		int min = arr[0];
		for (int i = 1; i < length; i++) {
			if (max < arr[i]) {
				max = arr[i];
			}
			if (min > arr[i]) {
				min = arr[i];
			}
		}

		System.out.println("max element is : " + max);
		System.out.println("min element is : " + min);

	}

}
