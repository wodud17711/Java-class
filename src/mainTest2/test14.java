package mainTest2;

public class test14 {

	public static void main(String[] args) {
		Controllable2[] arr = {new TV2(), new AirConditioner2()};
		
		for(Controllable2 c : arr) {
			c.turnOn();
		}

	}

}

interface Controllable2{
	void turnOn();
}

class TV2 implements Controllable2{
	public void turnOn() {
		System.out.println("TV 전원을 켭니다.");
	}
}

class AirConditioner2 implements Controllable2{
	public void turnOn() {
		System.out.println("에어컨 전원을 켭니다.");
	}
}