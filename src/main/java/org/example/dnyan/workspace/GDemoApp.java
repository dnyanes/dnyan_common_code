package org.example.dnyan.workspace;

import java.util.LinkedHashMap;
import java.util.Map;

public class GDemoApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "Engineering";
		
		char[] arr = s.toCharArray();
		
		Map<String, Integer> map = new LinkedHashMap<>();
		
		for(int i=0;i<arr.length;i++) {
			
			String charString = String.valueOf(arr[i]);
			
			if(map.containsKey(charString)) {
				Integer count = map.get(charString);
				count = count+1;				
				map.put(charString, count);
			}else {
				map.put(charString, 1);
			}
		}
		
		map.forEach((key,value) -> System.out.println("key :"+key+" value :"+value));
		
	}

}
