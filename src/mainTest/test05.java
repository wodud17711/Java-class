package mainTest;

public class test05 {

	public static void main(String[] args) {
		Car c = new Car("현대", "소나타", 220);
		
		System.out.println("브랜드: "+c.brand);
		System.out.println("모델: "+c.model);
		System.out.println("최고속도: "+c.maxSpeed+"km/h");
		
	}

}

class Car{
	String brand;
	String model;
	int maxSpeed;
	
	public Car(String brand, String model, int maxSpeed) {
		this.brand = brand;
		this.model = model;
		this.maxSpeed = maxSpeed;
	}
}