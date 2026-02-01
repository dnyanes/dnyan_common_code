package org.example.dnyan.workspace;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class HarDempApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> numbers = Arrays.asList("5","8","99","13","88","19");
		
		numbers.stream().map(strNum -> Integer.valueOf(strNum))
		.filter(num -> num%2 != 0).forEach(num -> System.out.println("num : "+num));
		
		Employee emp = new Employee(1,"A",10,"ABC");
		Employee emp1 = new Employee(2,"B",20,"DEF");
		Employee emp2 = new Employee(3,"C",30,"PQR");
		Employee emp3 = new Employee(4,"D",20,"XYZ");
		
		List<Employee> empList = new ArrayList<>();
		
		empList.add(emp);
		empList.add(emp1);
		empList.add(emp2);
		empList.add(emp3);
		
		//Optional<Employee> maxSalEmp = empList.stream().collect(Collectors.maxBy(Comparator.comparing(Employee :: getSal)));
        Optional<Employee> maxSalEmp = empList.stream().max(Comparator.comparing(Employee::getSal));

		System.out.println("max sal employee : "+ (maxSalEmp.isPresent() ? maxSalEmp.get():"Invalid Record"));
		
		System.out.println("Average salary of employee : "+
				empList.stream().mapToInt(Employee :: getSal).average());
		
		String input = "ababdsec";
		
		Character result =  input.chars()      //string stream
	             .mapToObj(i -> Character.toLowerCase(Character.valueOf((char) i))) //convert to lowercase & then to Character object
	             .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())) //store in a map with the count
	             .entrySet().stream()
	             .filter(entry -> entry.getValue() == 1L)
	             .map(entry -> entry.getKey())
	             .findFirst().orElse(null);
		
		System.out.println("got unique char :"+result);

	}

}
