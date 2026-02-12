package mainTest2;

public class test01 {

	public static void main(String[] args) {
		Animal a = new Dog();
		a.sound();

	}

}

class Animal{
	void sound() {
		System.out.println("돔룽리 소리를 냅니다.");
	}
}

class Dog extends Animal{
	void sound() {
		System.out.println("멍멍!");
	}
}