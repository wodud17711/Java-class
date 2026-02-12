package mainTest2;

public class test12 {

	public static void main(String[] args) {
		Device[] list = {new Laptop(), new Printer()};
		
		for(Device d : list) {
			d.turnOn();
		}

	}

}

interface Device{
	void turnOn();
}

class Laptop implements Device{
	public void turnOn() {
		System.out.println("노트북을 부팅합니다.");
	}
}

class Printer implements Device{
	public void turnOn() {
		System.out.println("프린터를 준비합니다.");
	}
}