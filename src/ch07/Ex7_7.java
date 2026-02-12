package ch07;

public class Ex7_7 {

	public static void main(String[] args) {
		Car car = null;
		FireEngine fe = new FireEngine();
		FireEngine fe2 = null;
		Ambulance Am = new Ambulance();
		
		fe.water();
		car = fe;
		fe2 = (FireEngine)car;
		fe2.water();
		Am.siren();
		
		
	}

}

class Car{
	String color;
	int door;
	
	void drive() {
		System.out.println("drive, Brrr~");
	}
	void stop() {
		System.out.println("stop!!!");
	}
}

class FireEngine extends Car{
	void water() {
		System.out.println("water!!!");
	}
}

class Ambulance extends Car{
	void siren() {
		System.out.println("wi~ woo~");
	}
}