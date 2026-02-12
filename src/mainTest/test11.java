package mainTest;

public class test11 {

	public static void main(String[] args) {
		
		Car3 c = new Car3("Tesla");
		Car3 c2 = new Car3("BMW", 120);
		
		c.display();
		c2.display();
		

	}

}

class Car3 {
	private String brand;
	private int speed;

	public Car3(String b) {
		this.brand = b;
		this.speed = 0;
	}

	public Car3(String b, int s) {
		brand = b;
		speed = s;
	}

	public void display() {
		System.out.println("브랜드: " + brand + ", 속도: " + speed);
	}
}