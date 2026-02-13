package mainTest3;

import java.util.HashSet;

public class test06 {

	public static void main(String[] args) {
		HashSet<Integer> numbers = new HashSet<>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(10);
		numbers.add(30);
		
		System.out.println("저장된 숫자: " + numbers);

	}

}
