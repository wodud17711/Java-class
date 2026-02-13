package mainTest3;

import java.util.LinkedList;

public class test04 {

	public static void main(String[] args) {
		LinkedList<String> animals = new LinkedList<>();
		animals.add("호랑이");
		animals.add("사자");
		animals.add("고양이");
		
		animals.removeFirst();
		
		System.out.println(animals);

	}

}
