package mainTest2;

public class test02 {

	public static void main(String[] args) {
		Shape s = new Circle();
		s.draw();
	}

}

class Shape{
	void draw() {
		System.out.println("도형을 그립니다.");
	}
}

class Circle extends Shape{
	void draw() {
		System.out.println("원을 그립니다.");
	}
}