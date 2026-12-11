package com.java_interview;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Day02 {
	
	// 08th December 2026	
	
	public static void main(String[] args) {
		
List<Employee> empList = new ArrayList<>();
		
		empList.add(new Employee(101, "shiva", 101, "active","Male", 2000));
		empList.add(new Employee(102, "raju", 102, "active","Female", 5000));
		empList.add(new Employee(103, "raju", 101, "inactive","Male", 6000));
		empList.add(new Employee(104, "shiva", 102, "inactive","Female", 4000));
		empList.add(new Employee(105, "bob", 103, "active", "Male", 3500));
		empList.add(new Employee(106, "alice", 103, "inactive","Female", 2500));
		empList.add(new Employee(107, "shiva", 103, "active", "Female", 5500));
		empList.add(new Employee(107, "shiva", 103, "active", "Female", 6500));
		
		
		// 04 Group a list of employees names by their Name's Length
		
				empList.stream()
				.map(Employee::getEmpName)
				.collect(Collectors.groupingBy(String::length,Collectors.toList()))
				.entrySet().stream()
				.forEach(System.out::println);
				
				
				// 05 Group Gender and Count occurrences of each gender in a list
				
				empList.stream()
				.collect(Collectors.groupingBy(Employee::getGender,Collectors.toList()))
				.entrySet().stream()
				.forEach(System.out::println);
				
				// 06 Group employees by department and calculate average salary 
				
				empList.stream()
				.collect(Collectors.groupingBy(Employee::getDeptId,
						Collectors.averagingDouble(Employee::getSalary)))
						.entrySet().stream()
						.forEach(System.out::println);
				
				
				// Bonus-08 Sort First By Name & "THEN" Sort by EmpId
				
				
				empList.stream()
				.sorted(Comparator.comparing(Employee::getEmpName)
						.thenComparing(Employee::getDeptId))
				.forEach(System.out::println);
				
			
				// Bonus-09 Group employees by department and Sort List Of Employees By Salar
				
				empList.stream()
				.collect(Collectors.groupingBy(Employee::getDeptId,
						Collectors.collectingAndThen(Collectors.toList(), 
								e -> e.stream()
									//.filter(e->{})
									.sorted(Comparator.comparing(Employee::getSalary).reversed())
									.limit(3)
									.toList()
								)))
					.entrySet().stream().forEach(System.out::println);
				
				
					// 1st 3 each empl sala =1000
					// next 3 each empl sala = 2000
				// next 4 eam emp Sala = 4000
				
	}

}
