package org.example.stream;

import java.util.*;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

public class EmployeeStreamDemo {

    public static void main(String[] args) {
        List<Employee> empList = Arrays.asList(
                new Employee(101,"Siva",101, new StringBuilder("active"),2000.0),
                new Employee(102,"Reddy",101, new StringBuilder("active"),5000.0),
                new Employee(103,"Raju",102, new StringBuilder("inactive"),6000.0),
                new Employee(104,"Shivam",102, new StringBuilder("inactive"),4000.0),
                new Employee(105,"bob",103, new StringBuilder("active"),3500.0),
                new Employee(106,"alice",103, new StringBuilder("inactive"),3500.0),
                new Employee(107,"Srinu",104, new StringBuilder("active"),3500.0)

        );

       Map<Integer, List<Employee>> empListBasedOnDept = empList.stream()
               .collect(Collectors.groupingBy(Employee ::getDeptId));

       //empListBasedOnDept.forEach((key, value) -> System.out.println(key + " - " + value));

       Map<Integer, Long> empCountByDept = empList.stream().collect(Collectors.groupingBy(Employee :: getDeptId, Collectors.counting()));
       //empCountByDept.forEach((k, v) -> System.out.println(k +" - "+v));

        Map<Integer, Integer> empCountByDeptByMap = empList.stream().collect(Collectors.toMap(Employee::getDeptId, v -> 1, Integer::sum));
        //empCountByDeptByMap.forEach((k, v) -> System.out.println(k +" - "+v));

       long activeEmpCount = empList.stream().filter(employee -> "active".equalsIgnoreCase(employee.getStatus().toString())).count();
       long inActiveEmpCount = empList.stream().filter(employee -> "inactive".equalsIgnoreCase(employee.getStatus().toString())).count();
        //System.out.println("active employee :"+activeEmpCount);
        //System.out.println("inactive employee :"+inActiveEmpCount);

       Employee maxSalEmp = empList.stream().max(Comparator.comparingDouble(Employee :: getSalary)).orElse(null);
        System.out.println("max sal emp :"+maxSalEmp);
       Employee minSalEmp = empList.stream().min(Comparator.comparingDouble(Employee :: getSalary)).orElse(null);
        System.out.println("min sal emp :"+minSalEmp);

        Map<Integer, Optional<Employee>> topSalaryEmpDeptWise = empList.stream()
                .collect(Collectors.groupingBy(Employee :: getDeptId,
                        Collectors.reducing(BinaryOperator.maxBy(Comparator.comparingDouble(Employee :: getSalary)))));

        topSalaryEmpDeptWise.forEach((key, value) -> System.out.println(key+" - "+value));

        Map<Integer, Employee> topSalaryEmpDeptWis1 = empList.stream()
                .collect(Collectors.groupingBy(Employee::getDeptId,
                        Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)), Optional::get)));

        topSalaryEmpDeptWis1.forEach((key, value) -> System.out.println(key+" - "+value));

        Map<Integer, Employee> topSalaryEmpDeptWis2 = empList.stream()
                .collect(Collectors.toMap(Employee :: getDeptId,
                        UnaryOperator.identity(),
                        BinaryOperator.maxBy(Comparator.comparingDouble(Employee::getSalary))));

        topSalaryEmpDeptWis2.forEach((key, value) -> System.out.println(key+" - "+value));
    }
}
