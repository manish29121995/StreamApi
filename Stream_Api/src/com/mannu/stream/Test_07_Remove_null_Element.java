package com.mannu.stream;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Test_07_Remove_null_Element {

	public static void main(String[] args) {
		List<String> asList = Arrays.asList(null,"java","python",null,"spring","aws","null",null,"Linux");
		List<String> values = asList.stream()
		.filter(Objects::nonNull)
		.collect(Collectors.toList());
	   System.out.println(values);
	}
}
