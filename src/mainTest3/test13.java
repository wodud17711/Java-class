package mainTest3;

import java.util.LinkedHashMap;

public class test13 {

	public static void main(String[] args) {
		LinkedHashMap<String, String> bookMap = new LinkedHashMap<>();
		bookMap.put("백설공주", "형제그림");
		bookMap.put("어린왕자", "생텍쥐페리");
		bookMap.put("홍길동전", "허균");
		
		for(String title : bookMap.keySet()) {
			System.out.println(title + " - " + bookMap.get(title));
		}

	}

}
