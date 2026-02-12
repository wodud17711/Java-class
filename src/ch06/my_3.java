package ch06;

public class my_3 {

	public static void main(String[] args) {
		Calculator cc = new Calculator();
		
		cc.add(5, 12);
		cc.sub(7, 4);
		cc.mul(3, 7);

	}

}

class Calculator{
//메서드
	int add(int a, int b) {return a+b;}
	int sub(int a, int b) {return a-b;}
	int mul(int a, int b) {return a*b;}
}