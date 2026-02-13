package mainTest3;

import java.util.HashMap;

public class test11 {

	public static void main(String[] args) {
		HashMap<String, Integer> ageMap = new HashMap<>();
		ageMap.put("영희", 25);
		ageMap.put("철수", 30);
		ageMap.put("민수", 28);
		
		for(String name : ageMap.keySet()) {
			System.out.println(name + "의 나이: " + ageMap.get(name));
		}

	}

}
