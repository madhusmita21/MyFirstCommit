package org.example;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class DuplicateWords {

	public static void main(String[] args) {

		String input ="this is a test case and yes this is the only a test case for execution";
		
		String [] words = input.toLowerCase().split(" ");
		
		Set<String> uniqueWord = new HashSet<>();
		Set<String> duplicates =new HashSet<>();
		
		for(String word: words) {
			if(!uniqueWord.add(word)) {
				duplicates.add(word);
				
				System.out.println("Duplicate words are: " + duplicates );
			}
			
			
			
			
		
		/*
		Map<String, Integer> word = new HashMap<>();
		for(String wordCount: words) {
			wordCount.put(word,word.get(word, 0) + 1);*/
		}
		System.out.println("Duplicate words are: " + duplicates );
	}

}
