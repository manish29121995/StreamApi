package com.mannu.stream;

import java.util.List;
import java.util.stream.Collectors;

public class Test_01_Print_Even_Numbers {

	public static void main(String[] args) {
		
		List<Integer> list = List.of(1,2,4,5,7,8,14,19,29,20,18);
		List<Integer> evenNumberList = list.stream()
		.filter(e->e%2==0)
		.collect(Collectors.toList());
		System.out.println(evenNumberList);
	}
}
