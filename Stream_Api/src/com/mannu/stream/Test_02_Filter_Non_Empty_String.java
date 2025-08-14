package com.mannu.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test_02_Filter_Non_Empty_String {

	public static void main(String[] args) {
		
		List<String> input = Arrays.asList("Java", "", "Python", "", "C++", " ");
		List<String> non_Empty_String = input.stream()
		.filter(e->!e.isBlank())
		// blank is introduced in java11 not in java 8
		.collect(Collectors.toList());
		System.out.println(non_Empty_String);
		System.out.println();
		
		List<String> collect = input.stream()
		.filter(e->!e.trim().isEmpty())
		.collect(Collectors.toList());
		System.out.println(collect);
	}
}
