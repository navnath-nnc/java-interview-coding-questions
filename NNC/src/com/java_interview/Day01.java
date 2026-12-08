package com.java_interview;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Day01 {
	
	// 07th December 20226
	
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
		
		/**** 01 Sort List Of Employees By Salary */
		
		empList.stream() 
		.mapToDouble(Employee::getSalary)
		.average()
		.ifPresent(e-> {
			System.out.println("round : "+Math.round(e));
		});
		
		System.out.println("Avarage : "+
		empList.stream() 
		.collect(Collectors.averagingDouble(Employee::getSalary)));
		
		/**** 06 Group employees by department and calculate average salary */
		
		empList.stream()
		.collect(Collectors.groupingBy(Employee::getDeptId,
				Collectors.averagingDouble(Employee::getSalary)))
		.entrySet().stream()
		.forEach(e-> System.out.println("Avg Dep : "+e));
		
		
		/*** 03 Partition Employee based on genders -> PARTITION & FlatMap */
		
		empList.stream()
		.collect(Collectors.partitioningBy(e-> !e.getGender().equals("Male")))
		.entrySet().stream()
		.flatMap(e-> e.getValue().stream())
		.forEach(System.out::println);
		
		
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
	}
}
