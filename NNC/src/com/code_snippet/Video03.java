package com.code_snippet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.java_interview.Employee;

public class Video03 {
	
	/** 	Code Snippet - Level : Hard -> Part 1
	 * 		https://www.youtube.com/watch?v=1qsi-HBqicA&t=28s
	 * 
	01 Find the Most Common First Letter Among All Employee Names
	02 Given a list of integers, compute the average of every 3-element sliding window
	03 Find the Longest Word in a Sentence Ignoring Case and Punctuation
	04 Find Top 3 Most Frequent Words in a Paragraph
	05 Reverse Each Word in a Sentence Using Streams */
	
	public static void main(String[] args) {
		
		List<Employee> empList = new ArrayList<>();
		
		empList.add(new Employee(101, "siva", 101, "active","Male", 2000));
		empList.add(new Employee(102, "reddy", 102, "active","Female", 5000));
		empList.add(new Employee(103, "raju", 101, "inactive","Male", 6000));
		empList.add(new Employee(104, "shivam", 102, "inactive","Female", 4000));
		empList.add(new Employee(105, "bob", 103, "active", "Male", 3500));
		empList.add(new Employee(106, "alice", 103, "inactive","Female", 3500));
		empList.add(new Employee(107, "srinu", 104, "active", "Female", 3500));
		
		
		/*****   ==========  PLAY GROUND   ==========   */
		
		
		
		/*****   End of PLAY GROUND   ==========   */
		
		
		/** 01 Find the Most Common First Letter Among All Employee Names */
		
		empList.stream()
			.map(e -> e.getEmpName().charAt(0))
			.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
			.entrySet().stream()
			// .max(Comparator.comparing(Map.Entry::getValue))
			.max(Map.Entry.comparingByValue())
			.ifPresent(System.out::println);
		
		Entry<Character,Long> mapChar =	empList.stream()
			.map(e -> e.getEmpName().charAt(0))
			.collect(Collectors.groupingBy(Function.identity(), 
					Collectors.counting()))
			.entrySet().stream()
			.max(Entry.comparingByValue())
			.orElseThrow();
		
		System.out.println("Most Common Firslt latter : "+mapChar);
		
		/** 02 Given a list of integers, compute the average of every 3-element sliding
		 * window */
		
			int[] inp = {4,8,8,4,15,16,23,42};
			int win =3;
			
			
			
			
			
		
			for(int i=0;i<=inp.length-win;i++) {
				int curSum = 0;
				for (int j=i;j<i+win;j++) {
					curSum += inp[j];
					System.out.println("curSum : "+curSum);
				}
					
				System.out.println("\tAvarage : "+(curSum/win));
			}
		
		
			
			
			
	}

}
