package org.example.dnyan.workspace;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ItcDempApp {
	
	
	
	public static void main(String[] args) {
		
		
		
		List<Employee> empList = new ArrayList<>();
		
		empList.add(new Employee(1, "abc", 100, "HR"));
		empList.add(new Employee(2, "abc", 100, "HR"));
		empList.add(new Employee(1, "abc", 100, "HR"));
		empList.add(new Employee(1, "abc", 100, "HR"));
		
		empList.remove(new Employee(1, "abc", 100, "HR"));

				 				 							
		
		
		List<Employee> employeeNameList = empList.stream().
				filter(emp -> emp.getSal() > 100000).collect(Collectors.toList());
		
	}

}
