package com.mannu.stream;

import java.util.List;

public class Test_06_find_min_max_value {

	public static void main(String[] args) {
		
		List<Integer> list = List.of(2,4,9,14,29,20,15,14,21,1);
		Integer maxNum = list.stream()
		.max(Integer::compare)
		.get();
		
		Integer minMum = list.stream()
		.min(Integer::compare)
		.get();
		
		System.out.println("Minimum Number : " + minMum);
		System.out.println("Maximum Number : " + maxNum );
	}
}
