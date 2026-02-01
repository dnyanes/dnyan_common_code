package org.example.dnyan.workspace;

public class MindDemoApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr1 = { 1, 2, 3, 4, 5, 6 };
		int[] arr2 = { 5, 4, 3, 1, 2 };
		MindDemoApp obj = new MindDemoApp();

		int element = obj.getExtraElement(arr1, arr2);

		System.out.println("unique element is : " + element);

	}

	public int getExtraElement(int[] arr1, int[] arr2) {

		int length1 = arr1.length;
		int length2 = arr2.length;
		boolean found = true;
		int element = 0;
		for (int i = 0; i < length1; i++) {

			for (int j = 0; j < length2; j++) {

				if (arr1[i] == arr2[j]) {
					found = true;
					break;
				} else {
					element = arr2[j];
					found = false;
				}

			}

			if (!found) {
				element = arr1[length1 - 1];
			}

		}

		return element;
	}

}
