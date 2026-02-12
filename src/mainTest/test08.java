package mainTest;

public class test08 {

	public static void main(String[] args) {
		
		int num = 5;
		
		System.out.println("PI의 값: "+ MathUtils.PI);
		System.out.println(num+"의 제곱: "+MathUtils.square(5));

	}

}

class MathUtils{
	public static final double PI = 3.141592;
	
	public static int square(int num) {
		return (int)Math.pow(num, 2);
	}
}