 package com.code_snippet;

import java.security.spec.DSAGenParameterSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.java_interview.Employee;

public class Video02 {
	
	
	/**  	Code Snippet - Level : Intermediate -> Part 2
	 * 		https://www.youtube.com/watch?v=NiUcuvT3W0o  - 
	 * 
	01 Find the highest-paid employee in each department
	02 Find all departments with more than 2 employees
	03 Find department with the highest average salary
	04 Find Most Frequent Character In String
	05 Find First Non Repeating Character In String */
	
	public static void main(String[] args) {
		
		
		List<Employee> empList = new ArrayList<>();
		
		empList.add(new Employee(101, "siva", 101, "active","Male", 2000));
		empList.add(new Employee(102, "reddy", 102, "active","Female", 5000));
		empList.add(new Employee(103, "raju", 101, "inactive","Male", 6000));
		empList.add(new Employee(104, "shivam", 103, "inactive","Female", 4000));
		empList.add(new Employee(105, "bob", 103, "active", "Male", 3500));
		empList.add(new Employee(106, "alice", 103, "inactive","Female", 3500));
		empList.add(new Employee(107, "srinu", 104, "active", "Female", 3500));
		
		
		/*****   ==========  PLAY GROUND   ==========   */
		
		
			empList.stream()
			.collect(Collectors.groupingBy(Employee::getDeptId,
								Collectors.maxBy(Comparator.comparing(Employee::getSalary))))
			.entrySet().stream().forEach(System.out::println);
			
			System.out.println();
		
		
		
			
		/*****   End of PLAY GROUND   ==========   */	
		
			empList.stream()
			.collect(Collectors.groupingBy(Employee::getDeptId,
					Collectors.maxBy(Comparator.comparing(Employee::getSalary))))
			.entrySet().stream().forEach(System.out::println);
		
		
		
		
		
		
		
		/*****   End of PLAY GROUND   ==========   */
		
		
		/** 01 Find the highest-paid employee in each department */
		
		Map<Integer, Optional<Employee>> depSal = empList.stream()
			.collect(Collectors.groupingBy(Employee::getDeptId,
					Collectors.maxBy(Comparator.comparing(Employee::getSalary)))); 
		
		
		depSal.entrySet().forEach(d -> System.out.println( d.getKey() + " : "+d.getValue()));
		
		/** 02 Find all departments with more than 2 employees */
		
			empList.stream()
				.collect(Collectors.groupingBy(Employee::getDeptId,Collectors.counting()))
				.entrySet()
				.stream()
				.filter(e -> e.getValue()>2)
				.map(Map.Entry::getKey) // Here removing the getValue() 
				.forEach(mp -> System.err.println(mp)); // Now -> Only getKey available
				
		/** 03 Find department with the highest average salary */
			
		System.out.println(	empList.stream()
				.collect(Collectors.groupingBy(Employee::getDeptId,
						Collectors.averagingDouble(Employee::getSalary)))
				.entrySet().stream()
				.max(Map.Entry.comparingByValue()));
					
		/** 04 Find Most Frequent Character In String*/
		
		String str = "Hello World";
		
		Map.Entry<String,Long> mapStrMx  = 	Arrays.stream(str.replaceAll("\\s+","").toLowerCase().split(""))
				.collect(Collectors.groupingBy(Function.identity(),
						LinkedHashMap::new,
						Collectors.counting()))
						.entrySet()
						.stream()
						.max(Map.Entry.comparingByValue())
						.orElseThrow();
		
		System.out.println(mapStrMx.getKey()+" --> str: "+mapStrMx.getValue());
			
		
		Map.Entry<Character,Long> mapCh = str.chars()
			.mapToObj(c -> (char)c)
			.collect(Collectors.groupingBy(
					Function.identity(), 
					LinkedHashMap::new,
					Collectors.counting()))
					.entrySet().stream()
					.max(Map.Entry.comparingByValue())
					.orElseThrow();
		
		System.out.println(mapCh.getKey()+" --> ch: "+mapCh.getValue());
		
		
		/** 05 Find First Non Repeating Character In String */
		
		Entry<String, Long> mapStrNon =	Arrays.stream(str.split(""))
				.collect(Collectors.groupingBy(Function.identity(),
						LinkedHashMap::new,
						Collectors.counting()))
				.entrySet()
				.stream()
				.filter(e -> e.getValue()==1)
				.findFirst()
				.orElseThrow();
		
		System.out.println("First Non repeat string : " +mapStrNon.getKey() + " : "+
						+mapStrNon.getValue());
		
		
		Entry<Character, Long> mapChrNon = str.chars()
				.mapToObj(c -> (char)c )
				.collect(Collectors.groupingBy(Function.identity(),
						LinkedHashMap::new,
						Collectors.counting()))
				.entrySet()
				.stream()
				.filter(e -> e.getValue()==1)
				.findFirst()
				.orElseThrow();
		
		System.out.println("First Non repeat char : " +mapChrNon.getKey() + " : "+
				+mapChrNon.getValue());
		
	}

}
