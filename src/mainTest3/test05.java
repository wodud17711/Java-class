package mainTest3;

import java.util.LinkedList;

public class test05 {

	public static void main(String[] args) {
		LinkedList<String> names = new LinkedList<>();
		names.add("지훈");
		names.add("서연");
		names.add("민수");
		
		System.out.println("마지막 이름: " + names.get(names.size()-1));

	}

}
