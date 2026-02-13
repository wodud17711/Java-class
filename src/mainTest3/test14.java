package mainTest3;

import java.util.TreeMap;

public class test14 {

	public static void main(String[] args) {
		TreeMap<String, String> capitalMap = new TreeMap<>();
		capitalMap.put("한국","서울");
		capitalMap.put("일본","도쿄");
		capitalMap.put("미국","워싱턴");
		
		for(String country : capitalMap.keySet()) {
			System.out.println(country +"의 수도는 "+ capitalMap.get(country));
			
		}

	}

}
