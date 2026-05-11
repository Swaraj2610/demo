package com.example.demo.strings;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseWords {

	public static void main(String[] args) {
		String s="ram is good boy";
		String [] words=s.trim().split("\\s+");
		Collections.reverse(Arrays.asList(words));
		System.out.println(String.join(" " , words));
		
		
//		stream
		List<String> asList = Arrays.asList(s.trim().split("\\s+"));
		Collections.reverse(asList);
		System.out.println(asList.stream().collect(Collectors.joining(" ")));
		
//		reverse word at its position
		String collect = Arrays.asList(s.trim().split("\\s+")).stream().map(m->new StringBuilder(m).reverse().toString().trim()).collect(Collectors.joining(" "));
		System.out.println(collect);
	}

}
