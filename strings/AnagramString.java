package com.example.demo.strings;

import java.util.Arrays;
import java.util.stream.Collectors;

public class AnagramString {
	public static void main(String[] args) {
			String s="abced";
			String t="decba";
			char a[]=s.toCharArray();
			char b[]=t.toCharArray();
			Arrays.sort(a);
			Arrays.sort(b);
			System.out.println(Arrays.equals(a,b));
			
			
//			stream
			
			boolean equals = s.chars().sorted().boxed().collect(Collectors.toList()).equals(t.chars().sorted().boxed().collect(Collectors.toList()));
			
			System.out.println(equals);
	}
}
