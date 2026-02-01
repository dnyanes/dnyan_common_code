package org.example.dnyan.workspace;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class FjDemoApp {

	public static void main(String[] args) {
		
		
		List<Integer> intList = Arrays.asList(45,67,45,34,98,89,10,98);
		
		Set<Integer> intSet = new HashSet<>();
		
		List<Integer> dupElementList = intList.stream().filter(num -> !intSet.add(num)).collect(Collectors.toList());
		
		dupElementList.forEach(num -> System.out.println("dup elements :"+num));
		
		intList.stream().map(num -> num.toString()).filter(numString -> numString.charAt(0) == '4')
		.forEach(numStr -> System.out.println("print num : "+numStr));
		
		Map<String, Integer> map = new HashMap<>();
		
		map.put("abc", 20);
		map.put("xyz", 50);
		map.put("pqr", 80);
		
		
		/*
		 * Map<String, Integer> sortedMap =
		 * map.entrySet().stream().sorted(Map.Entry.comparingByKey())
		 * .collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue,(e1,e2)
		 * -> e2, LinkedHashMap :: new));
		 */
		
		Map<String, Integer> sortedMap = map.entrySet().stream().sorted(Map.Entry.comparingByKey())
				.collect(Collectors.toMap(Map.Entry :: getKey, Map.Entry :: getValue,(e1,e2) -> e2,LinkedHashMap :: new));
		
		sortedMap.forEach((key,value) -> System.out.println("key :"+key+" Value :"+value));
		
		
		
		
	}
}
