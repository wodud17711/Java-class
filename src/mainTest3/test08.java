package mainTest3;

import java.util.HashSet;

public class test08 {

	public static void main(String[] args) {
		HashSet<String> names = new HashSet<>();
		names.add("지수");
		names.add("하늘");
		names.add("준호");
		
		boolean found = names.contains("하늘");
		System.out.println("하늘이라는 이름이 존재하나요? " + found);

	}

}
