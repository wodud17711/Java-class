package mainTest3;

import java.util.HashSet;

public class test07 {

	public static void main(String[] args) {
		HashSet<String> words = new HashSet<>();
		words.add("apple");
		words.add("banana");
		words.add("cherry");
		
		for (String w : words) {
			System.out.println(w);
		}

	}

}
