package ch04;

public class my_2 {

	public static void main(String[] args) {
		int num;
		for(num=0; num<=100; num++) {
			if(num%3==0 && num%5==0) {
				System.out.printf("%d ", num);
			}
		}

	}

}
