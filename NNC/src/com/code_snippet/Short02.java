package com.code_snippet;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Short02 {
	
	public static void main(String args[]) {
		
		
		int ar[] = {1,2,3,4,5,6,7};  // (A) Sort (B) reverse sort 
		
		Arrays.stream(ar)
		.mapToObj(Integer::new)
		.sorted((a,b)->b-a)
		.forEach(System.out::println);
		
		/** (A) When int array sorting no need to Type cast to Object(Integer) or Boxed*/
			
		Arrays.stream(ar)
			.sorted()	// --> Intermediate Operator
			.forEach(System.out::println); // --> Terminal Operator
			

				
			
		
		/** (B) But When int array sorting in reverse using Comparator 
		 * need to Type cast to Object(Integer) OR boxed */
			Arrays.stream(ar)
			.mapToObj(Integer::new) 
			//.boxed()
			.sorted(Comparator.reverseOrder()).forEach(System.out::println);
		
		
		
		List<Integer> lstInt = Arrays.asList(1,2,3,4,5,6,7);
		
			
			

				
				
				 /******   ======= PLAY GROUND ======== 
				 * 		Q(1). 3rd Highest   &&   Q(2). Find 4th & 5th Heighest */
		
				
				
				// (1) Find the 3rd Highest
				lstInt.stream()	   
					.sorted(Comparator.reverseOrder())
					.skip(2)
					.findFirst()
					.ifPresent(e-> System.out.println("21-Aug : "+e));
				
				// (2) Highest 4 to 5
					lstInt.stream()
						.sorted(Comparator.reverseOrder())
						.skip(3)
						.limit(2) // limit means total size of list limited
						.forEach(e->System.out.println("Highest 4 & 5 : "+e));
	}

}
