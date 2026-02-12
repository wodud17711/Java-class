package mainTest;

public class test04 {

	public static void main(String[] args) {
		Rectangle r = new Rectangle();
		
		System.out.println("면적: "+r.getArea());

	}

}

class Rectangle{
	int width = 10;
	int height = 20;
	
	public int getArea() {
		return width * height;
	}
}