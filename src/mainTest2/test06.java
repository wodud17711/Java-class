package mainTest2;

public class test06 {

	public static void main(String[] args) {
		Flyable f = new Bird2();
		f.fly();

	}

}

interface Flyable{
	void fly();
}

class Bird2 implements Flyable{
	public void fly() {
		System.out.println("새가 납니다.");
	}
}