package org.example.dnyan.workspace;

public class IdDemoApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String inputString = "one two three four five";
		String[] strArr = inputString.split(" ");
		String outputString = "";
		for (int i = 0; i < strArr.length; i++) {

			// System.out.println("element :"+strArr[i]);

			String strElement = strArr[i];
			char[] strElementArr = strElement.toCharArray();
			String revStringElement = "";
			for (int j = strElementArr.length - 1; j >= 0; j--) {
				revStringElement = revStringElement.concat(String.valueOf(strElementArr[j]));
			}

			if (i == strArr.length - 1) {
				outputString = outputString.concat(revStringElement);
			} else {
				outputString = outputString.concat(revStringElement + " ");
			}

		}

		System.out.println("output string : " + outputString);

	}

}
