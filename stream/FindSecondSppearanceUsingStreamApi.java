package com.example.demo.stream;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindSecondSppearanceUsingStreamApi {
	
	public static void main(String[] args) {
		String s="swiss";
		List<Character> list = s.chars().mapToObj(c->(char)c)
		.collect(Collectors
				.groupingBy(
						Function.identity(),
						LinkedHashMap::new,
						Collectors.counting())
				)
		.entrySet().stream().filter(f->f.getValue()==1).map(Map.Entry::getKey).toList();
		
		System.out.println(list);
				
	}
	
	

}
