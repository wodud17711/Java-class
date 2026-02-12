package mainTest2;

public class test08 {

	public static void main(String[] args) {
		Controllable c1 = new TV();
		Controllable c2 = new AirConditioner();
		
		c1.control();
		c2.control();

	}

}

interface Controllable{
	void control();
}

class TV implements Controllable{
	public void control() {
		System.out.println("TV를 켭니다.");
	}
}

class AirConditioner implements Controllable{
	public void control() {
		System.out.println("에어컨을 작동합니다.");
	}
}