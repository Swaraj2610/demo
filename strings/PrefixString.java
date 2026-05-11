package com.example.demo.strings;

public class PrefixString {
public static void main(String[] args) {
	String [] str={"flower", "flow", "flight"};
	
	if(str==null || str.length==0)System.out.println("empty");
	String pref=str[0];
	for(int i = 1; i < str.length; i++) 
		while (!str[i].startsWith(pref)) {
			pref = pref.substring(0, pref.length() - 1);
			if (pref.isEmpty())
				System.out.println("empty");
		}
	
	System.out.println(pref);
	
}}
