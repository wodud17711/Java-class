package ch04;

public class Exercise4_1 {

	public static void main(String[] args) {
		int x = 11;
		
		boolean one = 10 < x && x < 20;
		System.out.println(one);

		char ch = 'a';
		
		boolean two = !(ch==' ' || ch=='\t');
		System.out.println(two);
				
		boolean three = ch == 'x' || ch =='X';
		System.out.println(three);
		
		boolean four = '0' <= ch && ch <= '9';
		System.out.println(four);
		
		boolean five = 'a' <= ch && ch <= 'z' || 'A' <= ch && ch <= 'Z';
		System.out.println(five);
		
		int year = 2000;
		boolean six = (year%400 == 0 || year%4 == 0) && year%100 != 0;
		System.out.println(six);
		
		boolean powerOn = false;
		boolean seven = !powerOn;
		System.out.println(seven);
		
		String str = "no";
		boolean eight = str.equals("yes");
		System.out.println(eight);
		
	
	}

}
