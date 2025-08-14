package com.mannu.stream;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Test_04_Sort_In_Descending {

	public static void main(String[] args) {
		
		List<Integer> list = List.of(2,4,9,14,29,20,15,14,21,1);
		List<Integer> descNumber = list.stream()
		.sorted((o1, o2) ->o2-o1)
		// instead of 
		
		.collect(Collectors.toList());
		System.out.println(descNumber);
		
		List<Integer> desc = list.stream()
		.sorted(Comparator.reverseOrder())
		.collect(Collectors.toList());
		System.out.println(desc);
	}
	

}
