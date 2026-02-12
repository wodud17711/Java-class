package mainTest;

public class test10 {

	public static void main(String[] args) {
		Car2 c = new Car2();

		System.out.println("브랜드: " + c.brand);
		System.out.println("모델: " + c.model);

	}

}

class Vehicle {
	String brand = "현대";
}

class Car2 extends Vehicle {
	String model = "아반떼";
}