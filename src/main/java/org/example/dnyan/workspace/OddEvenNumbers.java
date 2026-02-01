package org.example.dnyan.workspace;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;


public class OddEvenNumbers {

	public static void main(String[] args) {
		List<Integer> numList = Arrays.asList(1,3,2,6,4,8,9,11);
		
		
		Map<Boolean, List<Integer>> result = numList.stream().collect(Collectors.partitioningBy(n -> n%2 ==0));
		
		List<Integer> evens = result.get(true);
		List<Integer> odds = result.get(false);
		
		System.out.println("even nums are : "+evens);
		
		System.out.println("odd nums are : "+odds);
		
		List<Employee> empList = new ArrayList<>();
		Employee emp1 = new Employee(1,"ram",10000,"HR");
		Employee emp2 = new Employee(1,"syam",15000,"FSADM");
		Employee emp3 = new Employee(1,"Daram",5000,"AMEX");
		Employee emp4 = new Employee(1,"pooja",9000,"HR");
		Employee emp5 = new Employee(1,"aditi",20000,"FSADM");
		Employee emp6 = new Employee(1,"vaibhav",30000,"AMEX");
		Employee emp7 = new Employee(1,"swapnil",50000,"HR");
		
		empList.add(emp1);
		empList.add(emp2);
		empList.add(emp3);
		empList.add(emp4);
		empList.add(emp5);
		empList.add(emp6);
		empList.add(emp7);
		
		Map<String, Employee> selectedEmpList = empList.stream().collect(Collectors.groupingBy(emp -> emp.getDepartment(), 
				Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingInt(emp -> emp.getSal())), Optional :: get)));
		
		selectedEmpList.forEach((key, value) -> System.out.println("key : "+key +"  value : "+value));
		
/****************************Anagram String example*************************************************/
		List<String> words = Arrays.asList("listen", "silent", "enlist", "rat", "tar", "art", "hello");

		        Map<String, List<String>> anagramGroups = words.stream()
		                .collect(Collectors.groupingBy(
		                        word -> word.chars()
		                                    .sorted()
		                                    .collect(StringBuilder::new,
		                                             StringBuilder::appendCodePoint,
		                                             StringBuilder::append)
		                                    .toString()
		                ));

		        anagramGroups.forEach((k, v) -> System.out.println(v));		
		
	}
}
