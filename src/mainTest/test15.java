package mainTest;

public class test15 {

	public static void main(String[] args) {

		Shape s = new Shape();
		Rectangle2 r = new Rectangle2(4, 5);
		
		s.getArea();
		r.getArea();
	}

}

class Shape{
	void getArea(){
		System.out.println("도형의 면적을 계산할 수 없습니다.");
	}
}

class Rectangle2 extends Shape{
	
	int width;
	int heigth;
	
	Rectangle2(int w, int h){
		width = w;
		heigth = h;
	}
	
	@Override
	void getArea() {
		System.out.println("사각형의 면적: "+width*heigth);
	}
}