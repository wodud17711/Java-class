package mainTest3;

import java.util.ArrayList;

public class test01 {

	public static void main(String[] args) {
		ArrayList<String> countries = new ArrayList<>();
		countries.add("한국");
		countries.add("일본");
		countries.add("미국");
		
		System.out.println("두 번째 나라: " +countries.get(1));

	}

}
