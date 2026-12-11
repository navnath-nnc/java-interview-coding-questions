package com.java_interview;

public class Day04 {
	
	// 10th December 2026
	public static void main(String[] args) {
		
		/***  	
		 * 
		 *		I/P - HELLO WORLD
				 
				O/P - WORLD HELLO */

		String input = "HELLO WORLD";

		String[] words = input.split(" ");

		String result = "";

		for (int i = words.length - 1; i >= 0; i--) {
		    result += words[i] + " ";
		}

		System.out.println(result.trim());
		
	}

}
