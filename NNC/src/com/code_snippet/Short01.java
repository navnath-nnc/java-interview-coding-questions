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
		
		// 2nd Non repeating => 4-November 2026: CITI -> CITI Karot interview
			
		// 2nd Non repeating => 14-October 2026: CITI -> CITI Karot interview
		
		// 2nd Non repeating => 22-September 2026: CITI -> CITI Karot interview
				
		// 2nd Non repeating => 15-September 2026: Altimetrik -> CITI Karot interview
			
		// 2nd Non repeating => 08-September 2026: AutoDesk
			
		// 2nd Non repeating => 02-September 2026 Rogers - Virtual with Rogers
			
		// 2nd Non repeating => 21-August: Rogers - Internal round 

		// 2nd Non repeating => 12-August: CITI Karat interivew 2:30 pm

		// 2nd Non repeating => 22-Jun:Deloitte && Cognizant 24-June:CITI -2026 
		
		// 2nd Non repeating => 19th May -2026 - Intact
		
		// 2nd Non repeating => 21st April-2026 - CGI - TD 3rd client round
		
		// 2nd Non repeating => 26th March-2026 - Wipro - TD 2nd client round
		
		// 2nd Non repeating => 25th March-2026 - JP Morgan
				
		// 2nd Non repeating => 13th March-2026 - Wipro - TD

		// 2nd Non repeating => 25th Feb-2026 - Scotia Bank
		
		// This Will Print 2nd Non repeating letter   20th Feb 2026 Altermetrik & Synchron
		
		// This Will Print 2nd Non repeating letter   5th Jan 2026 AutoDdesk

		// This Will Print 2nd Non repeating letter   2nd Dec CGI
		
		// This Will Print 2nd Non repeating letter   26 November 2026
		// This Will Print 2nd Non repeating letter
		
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
