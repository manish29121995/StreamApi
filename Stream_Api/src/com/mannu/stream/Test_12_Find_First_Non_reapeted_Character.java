package com.mannu.stream;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Test_12_Find_First_Non_reapeted_Character {

	public static void main(String[] args) {
		
		String s = "swiss";
		Character firstNonReapeted = s.chars()
		.mapToObj(c->(char)c)
		.collect(Collectors.groupingBy(e->e,LinkedHashMap::new,Collectors.counting()))
		.entrySet()
		.stream()
		.filter(e->e.getValue()==1)
		.map(Map.Entry::getKey)
		.findFirst()
		.orElse(null);
		System.out.println(firstNonReapeted);
		
		
		
	}
}
