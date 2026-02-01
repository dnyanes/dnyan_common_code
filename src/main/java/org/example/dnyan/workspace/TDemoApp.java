package org.example.dnyan.workspace;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TDemoApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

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
		
		//empList.stream().map(emp -> emp.getSal()+1000).collect(Collectors.toList()).forEach(emp ->System.out.println(emp));
		empList.stream().map(emp -> emp.getSal()+1000).toList().forEach(System.out::println);
		empList.stream().filter(emp -> emp.getSal()>10000).toList().forEach(System.out::println);
		
		
	}

}
