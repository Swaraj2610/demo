package com.example.demo.argo;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.context.annotation.Profile;
@Profile("DEV")
public class Question {
	public static void main(String[] args) {
		Consumer son=()->{
			Random random=new Random();
			System.out.println(random.nextInt(1,6));
		};
		son.get();
		
		String name="fabacdbabcd";
		char[] charArray = name.toCharArray();
		int sum=0;for(char c :charArray) sum^=c;
		int [] arr= {1,1,2,2,3,3,5};
		int sumn1=0;for(int c :arr) sumn1^=c; // Tc n Spc 1
		
		char c1=name.chars().mapToObj(c->(char)c)
		.collect(Collectors.groupingBy(a->a,Collectors.counting()))
		.entrySet()
		.stream().filter(f->f.getValue()==1)
		.map(Map.Entry::getKey).findFirst().orElse(null); // tc n sp k
		
		System.out.println((char)sum);
		System.out.println(sumn1);
		System.out.println(c1);
	
	}
	
}