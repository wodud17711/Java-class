package ch04;

public class Exercise4_3 {

	public static void main(String[] args) {
		int num1, num2;
		
		for(num1=1; num1<=6; num1++) 
			for(num2=1; num2<=6; num2++) 
				if(num1+num2==6) 
					System.out.printf("%d+%d=6%n",num1,num2);
	}
}
