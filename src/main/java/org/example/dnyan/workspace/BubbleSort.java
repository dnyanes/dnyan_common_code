package org.example.dnyan.workspace;

import java.util.Arrays;

public class BubbleSort {

	public void bubbleSort(int arr[]) {
		int len = arr.length;

		for (int i = 0; i < len - 1; i++) {
			for (int j = 0; j < len - i - 1; j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}

		}
	}

	public void printArray(int arr[]) {
		Arrays.stream(arr).forEach(n -> System.out.print(n + " "));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BubbleSort obj = new BubbleSort();
		int arr[] = { 64, 34, 25, 12, 22, 11, 90 };
		System.out.println("Before sorting.");
		obj.printArray(arr);
		obj.bubbleSort(arr);
		System.out.println("\nAfter sorting.");
		obj.printArray(arr);

	}

}
