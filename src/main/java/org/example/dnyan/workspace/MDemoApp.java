package org.example.dnyan.workspace;

import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class MDemoApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Map<String, Integer> map = new HashMap<>();
		map.put("m", 5000 );
		map.put("x", 100 );
		map.put("k", 500 );
		map.put("a", 1000 );
		
		System.out.println("Before sorting...");
		
		map.forEach((key,value) -> System.out.println("key : "+key +" value : "+value));
		
		List<Entry<String, Integer>> list = new LinkedList<>(map.entrySet());
		
		Collections.sort(list, new Comparator<Entry<String, Integer>>() {

			@Override
			public int compare(Entry<String, Integer> o1, Entry<String, Integer> o2) {
				// TODO Auto-generated method stub
				return o1.getValue().compareTo(o2.getValue());
			}
		});
		System.out.println("After sorting...");
		list.stream().forEach(entry -> System.out.println("Key : "+entry.getKey()+" value : "+entry.getValue()));

	}

}
