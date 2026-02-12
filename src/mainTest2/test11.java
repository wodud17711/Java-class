package mainTest2;

public class test11 {

	public static void main(String[] args) {
		Shape2 s = new Triangle2();
		Colorable c = new Triangle2();
		
		s.draw();
		c.setColor("빨간");

	}

}

abstract class Shape2{
	public abstract void draw();
}

interface Colorable{
	void setColor(String color);
}

class Triangle2 extends Shape2 implements Colorable{
	public void draw() {
		System.out.println("삼각형을 그립니다.");
	}
	
	public void setColor(String color) {
		System.out.println(color + "색을 입힙니다.");
	}
}