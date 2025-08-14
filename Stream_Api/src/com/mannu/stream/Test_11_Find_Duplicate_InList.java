package com.mannu.stream;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Test_11_Find_Duplicate_InList {

	public static void main(String[] args) {
		List<String> asList = Arrays.asList("java",
				"spring","javascript","spring","html","java","react");
		Set<String> duplicate = asList.stream()
       .collect(Collectors.groupingBy(e->e,Collectors.counting()))
       .entrySet()
       .stream()
       .filter(e->e.getValue()>1)
       .map(Map.Entry::getKey).collect(Collectors.toSet());
		System.out.println(duplicate);System.out.println();
		
		// approach-2
		
		HashSet<String> set = new HashSet<String>();
		Set<String> collect = asList.stream()
		.filter(e->!set.add(e))
		.collect(Collectors.toSet());
		System.out.println(collect);
	}
}
