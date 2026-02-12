package mainTest;

public class test17 {

	public static void main(String[] args) {
		Car1 c = new Car1();
		
		c.startCar();

	}

}

class Engine{
	void start() {
		System.out.println("엔진이 가동됩니다.");
	}
}

class Car1{
	Engine e;
	
	Car1(){
		e= new Engine();
	}
	
	void startCar() {
		e.start();
	}
}