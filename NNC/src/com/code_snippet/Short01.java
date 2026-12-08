 package com.code_snippet;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Short01 {

	public static void main(String[] args) {
		
		
		String str = "swiass";
		
		/** ==================   PLAY GROUND ====================*/

		
				Arrays.stream(str.split(""))
				.collect(Collectors.groupingBy(Function.identity(),
				LinkedHashMap::new,Collectors.counting()))
				.entrySet().stream()
				.filter(e->e.getValue()==1)
				.skip(1).limit(1)
				.forEach(System.out::println);
		
		
		Map<String,Integer> map2 = new LinkedHashMap<String, Integer>();
		for (String s : str.split("")) {
			if (map2.containsKey(s))
				map2.put(s, map2.get(s)+1);
			else
				map2.put(s, 1);
		}
		
		System.out.println(map2 + "\n" + map2.keySet( )+ "\n" + map2.values());
		
		for (String e : map2.keySet())
			System.out.println(e);
				
		for (Integer e : map2.values())	
			System.out.println(e);
		
		/** END OF PLAY GROUND ====================*/
		
		
		
		Arrays.stream(str.split(""))
			// .collect(Collectors.groupingBy(Function.identity()
		.collect(Collectors.groupingBy( e-> e
							,LinkedHashMap::new
							,Collectors.counting()))
							.entrySet()
							.stream()
							.filter(e -> e.getValue()==1)
							.skip(1)
							.findFirst()
							.ifPresent(System.out::println);
							//.ifPresent(e -> 
								//System.out.println("2nd Non repeating letter : "+e));
		
		// This Will Print 1st Non repeating letter
		Map.Entry<String,Long> mapCh = Arrays.stream(str.split(""))
			.collect(Collectors.groupingBy(Function.identity()
					,LinkedHashMap::new
					,Collectors.counting()))
				.entrySet()
				.stream()
				.filter(e->e.getValue()==1)
				.findFirst()
				.orElseThrow();
			
		System.out.println("1st Non repeating letter : "+mapCh);
	}
}
