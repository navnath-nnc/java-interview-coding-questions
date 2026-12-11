package com.java_interview;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day03 {
	
	//09th December 2026
	public static void main(String[] args) {
		
		
		List<Integer> list =
		            Arrays.asList(1, 0, 3, 0, 2, 0, 6, 0, 4, 0, 7, 9, 8);
		
		
				list.stream()
				.collect(Collectors.partitioningBy(e-> e == 0))
				.entrySet().stream()
				.flatMap( e-> e.getValue().stream())
				.forEach(System.out::println);
		
		
				System.out.println();

		        List<Integer> result = Stream.concat(

		            // Put all zeros first
		            list.stream().filter(n -> n == 0),
		            // Non-zero numbers in descending order
		            list.stream().filter(n -> n != 0)
		                .sorted(Comparator.reverseOrder())

		        ).collect(Collectors.toList());
				
				//String output = result
				//.map(String::valueOf)
				//.collect(Collectors.joining(,);

		        System.out.println(result);

		
		
	}

}
