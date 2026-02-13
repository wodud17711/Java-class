package mainTest3;

import java.util.ArrayList;

public class test03 {

	public static void main(String[] args) {
		ArrayList<Integer> number = new ArrayList<>();
		number.add(5);
		number.add(10);
		number.add(15);
		
		int sum = 0;
		for (int n : number) {
			sum += n;
		}
		
		System.out.println("총합: " +sum);

	}

}
