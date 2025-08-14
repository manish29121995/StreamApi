package com.mannu.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test_05_Count_num_string_starts_with_specific {

	public static void main(String[] args) {
		
		List<String> asList = Arrays.asList("java","javascript","html","jug","c++","july","spring");
		Long collect = asList.stream()
		.filter(e->e.startsWith("j"))
		.collect(Collectors.counting());
		System.out.println(collect);
	}
}
