package com.example.demo.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FindAllMissingNumbersFromList {
	public static List<Integer> missingElements(int[] arr){
		List<Integer> missingList=new ArrayList<>();
		if (arr == null || arr.length == 0)return missingList;
	        
		int min=arr[0];
		int max=arr[0];
		Set<Integer> set=new HashSet<>();
		for(int i:arr) {
			set.add(i);
			if(i<min)min=i;
			if(i>max)max=i;
		}
		for(int i=min;i<=max;i++)if(!set.contains(i))missingList.add(i);
		return missingList;
	}
	
	public static void main(String[] args) {
		int[] arr={1,1,2,2,5,8,10};
		int min=Arrays.stream(arr).min().getAsInt();
		
		int max=Arrays.stream(arr).max().getAsInt();
		
		Set<Integer> setInt = Arrays.stream(arr).boxed().collect(Collectors.toSet());
		
		List<Integer> list = IntStream.range(min, max).boxed().filter(f->!setInt.contains(f)).toList();
		System.out.println(list);
		
		System.out.println(missingElements(arr));

	}

}
