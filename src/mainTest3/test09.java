package mainTest3;

import java.util.LinkedHashSet;

public class test09 {

	public static void main(String[] args) {
		LinkedHashSet<String> cities = new LinkedHashSet<>();
		cities.add("서울");
		cities.add("부산");
		cities.add("서울");
		cities.add("대구");
		
		System.out.println(cities);

	}

}
