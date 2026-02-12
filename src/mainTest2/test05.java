package mainTest2;

public class test05 {

	public static void main(String[] args) {
		Animal4 a = new Tiger();
		a.display();
	}
}

abstract class Animal4{
	abstract void display();
}

class Tiger extends Animal4{
	public void display() {
		System.out.println("호랑이입니다.");
	}
}