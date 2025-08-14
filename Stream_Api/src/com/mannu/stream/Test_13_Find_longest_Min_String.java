package com.mannu.stream;

import java.util.List;

public class Test_13_Find_longest_Min_String {

	public static void main(String[] args) {
		
		List<String> list = List.of("Apple","Banana","Communication","Manish","Mango");

		Integer min = list.stream()
		.map(String::length)
		.sorted()
		.findFirst()
		.orElse(null);
		System.out.println(min);
		
		String maxString = list.stream()
		.max((o1, o2) -> Integer.compare(o1.length(), o2.length()))
		.get();
		
		String minString = list.stream()
		.min((o1, o2) -> Integer.compare(o1.length(), o2.length()))
		.get();
		
		System.out.println("Maximun String : " + maxString);
		System.out.println("Minimun String : " + minString);
	}
}
