package org.example.dnyan.workspace;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class OneDempApp {

	public static void main(String[] args) {
		
		//String s = "freedom";
		String s1 = "freedomzz";
		
		//eedfmor
		
		//eezzdfmor
		
		char[] arr = s1.toCharArray();
		
		int length =arr.length;
		String temp = String.valueOf(arr[0]);
		String dupCharString = "";
		String finalString = "";
		List<String> uniqueStringLst = new ArrayList<>();
		uniqueStringLst.add(temp);
		for(int i=1;i<length;i++) {			
			String charString = String.valueOf(arr[i]);
			if(temp.equals(charString)) {
				dupCharString = temp.concat(charString);
				finalString = finalString.concat(dupCharString);
				uniqueStringLst.remove(temp);
			}else {
				uniqueStringLst.add(charString);
				temp = charString;
			}
		}		
		Collections.sort(uniqueStringLst);
		String uniqCharString = "";
		for(int i=0;i<uniqueStringLst.size();i++) {
			uniqCharString = uniqCharString.concat(uniqueStringLst.get(i));
		}
		finalString = finalString.concat(uniqCharString);
		System.out.println("final String : "+finalString);
	}
	
	
}
