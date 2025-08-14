package com.mannu.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test_03_Change_String_into_Uppercase {

  public static void main(String[] args) {
	List<String> stringList = Arrays.asList("manish","java","springboot","microservices","linux");
	List<String> uppercase = stringList.stream()
	.map(String::toUpperCase)
	.collect(Collectors.toList());
	System.out.println(uppercase);
}
}
