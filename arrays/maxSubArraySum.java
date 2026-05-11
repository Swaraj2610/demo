package com.example.demo.arrays;

public class maxSubArraySum {
	public static void main(String[] args) {
		int arr[]= {-2, 1, -3, 4, -1, 2, 1, -5, 4};
		int maxSoFar=arr[0],currentMax=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			currentMax=Math.max(arr[i], currentMax+arr[i]);
			maxSoFar=Math.max(currentMax, maxSoFar);
		}
		System.out.println(maxSoFar); 
		
		
		
		int maxTotal = Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++) {
			int currSum=0;
					for (int j = i; j < arr.length; j++) {
						currSum+=arr[j];
						if(currSum>maxTotal)maxTotal=currSum;
					}
		}
		System.out.println(maxTotal);
	}
}
