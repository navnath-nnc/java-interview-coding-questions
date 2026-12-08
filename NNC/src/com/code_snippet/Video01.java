package com.code_snippet;

import java.lang.classfile.ClassFile.Option;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

import com.java_interview.Employee;

public class Video01 {
	
	
	

	
	
	public static void main(String[] args) {
		
		
		/**     Code Snippet - Level : Intermediate -> Part 1
		 * 		https://www.youtube.com/watch?v=G_38KUzyK_A
		 * 
		 * 		01 Sort List Of Employees By Salary
				02 Calculate the average salary.
				03 Partition Employee based on genders  ->  	PARTITION & FlatMap
				04 Group a list of employees names by their Name's Length
				05 Group Gender and Count occurrences of each gender in a list
				06 Group employees by department and calculate average salary 
				
		**Bonus-07 Sort by EmpId -> Using Comparator.compare(a,b) -> Lambda Function		
		**Bonus-08 Sort First By Name & "THEN" Sort by EmpId
		**Bonus-09 Group employees by department and Sort List Of Employees By Salary */		
					
		List<Employee> empList = new ArrayList<>();
		
		empList.add(new Employee(101, "shiva", 101, "active","Male", 2000));
		empList.add(new Employee(102, "raju", 102, "active","Female", 5000));
		empList.add(new Employee(103, "raju", 101, "inactive","Male", 6000));
		empList.add(new Employee(104, "shiva", 102, "inactive","Female", 4000));
		empList.add(new Employee(105, "bob", 103, "active", "Male", 3500));
		empList.add(new Employee(106, "alice", 103, "inactive","Female", 3500));
		empList.add(new Employee(107, "shiva", 103, "active", "Female", 3500));
		
		
		/*****   ==========  PLAY GROUND   ==========   */
		
				//System.out.println("Prtoin : "+
				empList.stream()
				.collect(Collectors.partitioningBy(e-> !e.getGender().equals("Male")))
				.entrySet().stream()
				.flatMap(e-> e.getValue().stream())
				.forEach(System.out::println);
				
				empList.stream()
				.collect(Collectors.groupingBy(Employee::getDeptId,
						Collectors.averagingDouble(Employee::getSalary)))
				.entrySet().stream()
				.forEach(e-> System.out.println("Avg Dep : "+e));
		
				empList.stream() 
				.mapToDouble(Employee::getSalary)
				.average()
				.ifPresent(e-> {
					System.out.println("round : "+Math.round(e));
					
				});
				
				
				
				
				
				
				
		
		
		
					
					
		/*****   End of PLAY GROUND   ==========   */
		
		
		
		/**  01 Sort List Of Employees By Salary */
				
				empList.stream()
				.map(Employee::getSalary)
				.sorted()
				.forEach(e-> System.out.println("Sorted : "+e));
					
				empList.stream()
				.map(Employee::getSalary)
				.sorted((a,b)-> b-a)
				.forEach(e-> System.out.println("Reverse Sorted : "+e));
				
				empList.stream()
				.sorted((a,b)-> a.getSalary() - b.getSalary())
				.forEach(System.out::println);
				
				empList.stream()
				.sorted(Comparator.comparing(Employee::getSalary).reversed())
				.forEach(e-> System.out.println("Sorted Reverse : "+e));

				for (Employee employee : empList.stream()
						.sorted(Comparator.comparing(Employee::getSalary).reversed())
						.toList())
					System.out.println(employee);

				
				List<Employee> emp = empList.stream()
						.sorted(Comparator.comparing(Employee::getSalary,Comparator.reverseOrder()))
						.collect(Collectors.toList());
						
				for (Employee employee : emp) System.out.println(employee.toString());
				
				
		
		/** 02 Calculate the average salary of a list of Employee objects using Java streams */
				
				// 26/03/2026 - Wipro-TD
				
					empList.stream()
						.mapToDouble(Employee::getSalary)
						.average()
						.ifPresent(e->System.out.println(e));
						
				System.out.println("Avg Sal 2n Dec CGI : "
								+ empList.stream().collect(Collectors.averagingDouble(Employee::getSalary)));
				
				double avarage = empList.stream()
							.collect(Collectors.averagingDouble(Employee::getSalary));
				System.out.println("Avarage Salary : "+avarage);
				
				double optDbl = empList.stream()
							.mapToDouble(Employee::getSalary)
							.average()
							.orElse(0.0);// if no orElse() -> returns OptionalDouble
				System.out.println("Opt Avarage : "+optDbl);
		
		
		/** 03 Partition Employee based on genders */
				
		Map<Boolean,List<Employee>> mapGenEmp = empList.stream()
				.collect(Collectors.partitioningBy(e -> e.getGender().equals("Male")));
		
		mapGenEmp.entrySet().stream().flatMap(e->e.getValue().stream())
			.forEach(e->System.out.println("Partion - FlatMap "+e));
		
		
		for (Employee empl : mapGenEmp.get(true) ) {
			System.out.println(empl.getEmpId()+" : "+empl.getGender());
		}
		
		for (Employee empl : mapGenEmp.get(false) ) {
			System.out.println(empl.getEmpId()+" : "+empl.getGender());
		}
		
		
		/** 04 Group a list of employees names by their length using names */
		
		Map<Integer, List<String>> lengStr = empList.stream()
			.map(em -> em.getEmpName())
			.collect(Collectors.groupingBy(String::length));
		
		lengStr.entrySet().forEach(lg -> System.err.println("Name Length "
										+lg.getKey() +" : "+lg.getValue()));
		
		
					
		/** 05 Group Gender and Count occurrences of each gender in a list */
		
		
		Map<String,Long>	genCount = 	empList.stream()
					.collect(Collectors.groupingBy(Employee::getGender,Collectors.counting()));
		
		genCount.entrySet().forEach(gc -> System.out.println(gc.getKey() + " : "+gc.getValue()));
		
		
		
		/** 06 Group employees by department and calculate average salary */
		
		
		empList.stream().collect(Collectors.groupingBy(Employee::getDeptId
								,Collectors.averagingDouble(Employee::getSalary)))
				.entrySet().stream()
				.forEach(System.out::println);
		
		Map<Integer,Double> avgDepSal =		empList.stream()
					.collect(Collectors.groupingBy(Employee::getDeptId,
							Collectors.averagingDouble(Employee::getSalary)));
		
		avgDepSal.entrySet().forEach( ads -> System.err.println(ads.getKey() +" : "+ads.getValue()));	
		
		
		
		/** Bonus-07 Sort by EmpId -> Using Comparator.compare(a,b) -> Lambda Function */
		
				empList.stream()
				.sorted((a,b)-> {
						if(a.getEmpId()>b.getEmpId())
			            	return 1;
			            else 
			            	return -1;
				})
				.forEach(System.out::println);
		
		
				
				
		/** Bonus-08 Custom sorting -> First By Name & Then EmpId*/
		
			empList.stream()
				.sorted(Comparator.comparing(Employee::getEmpName)
						.thenComparing(Employee::getEmpId))
				.forEach(System.out::println);
		
		
		
			
		/** Bonus-09 Group employees by department and Sort List Of Employees By Salary */
		
				empList.stream()
				.collect(Collectors.groupingBy(Employee::getDeptId
					,Collectors.collectingAndThen(Collectors.toList(),
					 e ->  { e.sort(Comparator.comparing(Employee::getSalary));
						 	return e;
					 })))
				.entrySet().stream()
				.forEach(System.out::println);

	}
	

}
