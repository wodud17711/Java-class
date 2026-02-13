package mainTest3;

import java.util.HashMap;

public class test12 {

	public static void main(String[] args) {
		HashMap<String, Integer> scoreMap = new HashMap<>();
		scoreMap.put("지훈", 90);
		scoreMap.put("수진", 85);
		
		int score = scoreMap.get("지훈");
		System.out.println("지훈의 점수: " + score);

	}

}
