package org.example.dnyan.workspace;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ADemoApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		List<Integer> myList = Arrays.asList(10,15,8,49,25,98,64,98,32,15,72);
		
		Set<Integer> items = new HashSet<>();
		
		myList.stream().filter(n -> !items.add(n))
		.forEach(num -> System.out.println("number : "+num));
		
		
		
		int[] arr = {256,56,28, 16, 51, 95, 95, 52, 86, 256, 36, 95, 256, 5 ,72 };
		
		List<Integer> numList = Arrays.asList(256,56,28, 16, 51, 95, 95, 52, 86, 256, 36, 95, 256, 5 ,72);
		
		Optional<Integer> secondLargstNum = numList.stream().sorted(Collections.reverseOrder()).skip(3).findFirst();
		
		System.out.println("second Largest num ="+secondLargstNum);
		
		//System.out.println("num : "+intStream.filter(x->x<integer2).max((x,y)->x.compareTo(y)).get());
		
		int size = arr.length;
	      Arrays.sort(arr);
	      System.out.println("\nsorted Array ::"+Arrays.toString(arr));
	      int res = arr[size-2];
	      System.out.println("2nd largest element is ::"+res);
		
		
		System.out.println();
		
		
		
		
	}

}
