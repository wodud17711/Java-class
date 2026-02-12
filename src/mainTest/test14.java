package mainTest;

public class test14 {

	public static void main(String[] args) {

	System.out.println(MathUtil.add(2, 3));
	System.out.println(MathUtil.add(2.5, 3));
	System.out.println(MathUtil.add(1, 2, 3));

	}

}

class MathUtil{
	static int add(int a, int b) {
		return a+b;
	}
	static double add(double a, double b) {
		return a+b;
	}
	static int add(int a, int b, int c) {
		return a+b+c;
	}
}