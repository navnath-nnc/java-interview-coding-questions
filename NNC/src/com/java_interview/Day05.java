package com.java_interview;

import java.util.*;
import java.util.stream.Collectors;

public class Day05 {
	
	
	// 11th Dec 2026
	public static void main(String[] args) {
		
		
	
		List<Employee> empList = new ArrayList<>();
		
		empList.add(new Employee(101, "siva", 101, "active","Male", 2000));
		empList.add(new Employee(102, "reddy", 102, "active","Female", 5000));
		empList.add(new Employee(103, "raju", 101, "inactive","Male", 6000));
		empList.add(new Employee(104, "shivam", 103, "inactive","Female", 4000));
		empList.add(new Employee(105, "bob", 103, "active", "Male", 3500));
		empList.add(new Employee(106, "alice", 103, "inactive","Female", 3500));
		empList.add(new Employee(107, "alice", 103, "inactive","Female", 2000));
		empList.add(new Employee(108, "alice", 103, "inactive","Female", 1000));
		empList.add(new Employee(109, "srinu", 104, "active", "Female", 3500));
		
		
		/** Question 01 Find the highest-paid employee in each department */
		
			empList.stream()
			.collect(Collectors.groupingBy(Employee::getDeptId
						,Collectors.maxBy(Comparator.comparing(Employee::getSalary))))
			.entrySet().stream()
			.forEach(System.out::println);
			
			System.out.println();
			
		/** Question 02 Find the Top 3-highest-paid employee in each department */
			
			empList.stream()
			.collect(Collectors.groupingBy(Employee::getDeptId, 
						Collectors.collectingAndThen(Collectors.toList(), 
								e-> e.stream()
									.sorted((a,b)-> b.getSalary()-a.getSalary())
									.limit(3)
									.toList())))
							.entrySet().stream()
							.forEach(System.out::println);
		
				// 1st 3 each empl sala =1000
				// next 3 each empl sala = 2000
				// next 4 eam emp Sala = 4000
			
				// according to the bus-req all 
	}

}
