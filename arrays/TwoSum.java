package com.example.demo.arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
	
	public static int[] twoSum(int[]arr,int target) {
		Map<Integer, Integer> map=new HashMap<>();
		
		for(int i=0;i<arr.length;i++) {
			int diff=target-arr[i];
			if(map.containsKey(diff))return new int[] {map.get(diff),i};
			
			map.put(arr[i], i);
		}
		
		return new int[] {};
	}
public static void main(String[] args) {
	int arr[]={1,2,3,5,8};
	Arrays.stream(twoSum(arr, 13)).forEach(System.out::print);
	
}
}
