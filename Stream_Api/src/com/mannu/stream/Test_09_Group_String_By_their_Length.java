package com.mannu.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test_09_Group_String_By_their_Length {

	public static void main(String[] args) {
		List<String> asList = Arrays.asList("String","java","python",
			"communication","spring","aws","null","Multinational","Linux");
		/*
		 * Map<String,List<Integer>> collect = asList.stream()
		 * .collect(Collectors.groupingBy(e->e,Collectors.mapping(String::length,
		 * Collectors.toList())));
		 * 
		 * for(Entry<String, List<Integer>> entry : collect.entrySet()) { String key =
		 * entry.getKey(); List<Integer> value = entry.getValue(); System.out.print(key
		 * + " "); System.out.println(value); }
		 */
		
		Map<Integer, List<String>> length = asList.stream()
		.collect(Collectors.groupingBy(String::length));
		
		for(Map.Entry<Integer, List<String>> entry : length.entrySet()) {
			System.out.println(entry.getKey()  + " " + entry.getValue());
		}

	}
}
