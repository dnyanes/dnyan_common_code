package org.example.dnyan.workspace;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamGroupBy {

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
		/*
		Map<String, Employee> topEmployees =empList.stream()
				.collect(Collectors.groupingBy(e ->e.getDepartment(), 
						Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingInt(e -> e.getSal())), Optional::get)));
		
		topEmployees.forEach((key,value) -> System.out.println("key :"+key+" value :"+value));

        System.out.println(empList.stream()
		.collect(Collectors.toMap(Employee::getDepartment, Function.identity(), BinaryOperator.maxBy(Comparator.comparingInt(Employee::getSal)))));
*/
        Map<String, Employee> topEmployees = empList.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingInt(Employee::getSal)), Optional :: get)));

        System.out.println("topEmployees :"+topEmployees);

        Map<String, Employee> topEmployeesMap = empList
                .stream()
                .collect(Collectors.toMap(Employee::getDepartment,Function.identity(), BinaryOperator.maxBy(Comparator.comparingInt(Employee::getSal))));

        System.out.println("topEmployees again:"+topEmployeesMap);

        empList.stream().map(Employee::getSal).sorted().forEach(System.out::println);

        Integer maxSal = empList
                .stream()
                .map(Employee::getSal)
                .distinct().min(Comparator.reverseOrder())
                .orElse(null);

        System.out.println("max sal :"+maxSal);

        Integer secondMaxSal = empList
                .stream()
                .map(Employee::getSal)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(null);
        System.out.println("second max sal :"+secondMaxSal);

	}

}
