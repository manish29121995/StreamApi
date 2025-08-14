package com.mannu.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test_10_Count_Occurence_Each_word {

	public static void main(String[] args) {
		
		List<String> asList = Arrays.asList("java",
				"spring","javascript","spring","html","java","react","aws","java","html","aws");
		
		Map<String,Long> collect = asList.stream()
		.collect(Collectors.groupingBy(e->e,Collectors.counting()));
		
		collect.forEach((t, u) -> {
		System.out.println(t + "  " + u);
		});
	}
	
}
