package org.example.dnyan.workspace;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FDemoApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String[] arr = {"ace", "boom", "crew", "dog", "eon","ace"};
		
		//create Stream of array
		Stream stream = Stream.of(arr);
		
		//find distinct element from array
		stream.distinct().forEach(el -> System.out.println("element : "+el));
		
		//convert array into List
		List<String> strList = Arrays.asList(arr);
		//find occurrences of each element in a list
		strList.stream().distinct().forEach(element -> System.out.println("element : "+element+" occurs at : "+Collections.frequency(strList, element)));
		
		
		
		
	}

}
