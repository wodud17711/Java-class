package mainTest2;

public class test15 {

	public static void main(String[] args) {
		Animal6[] list = {new Dog6(), new Cat6()};
		
		for(Animal6 a : list) {
			a.makeSound();
		}

	}

}

abstract class Animal6 {
	abstract void makeSound();
}

class Dog6 extends Animal6{
	@Override
	void makeSound() {
		System.out.println("멍멍!");
	}
}

class Cat6 extends Animal6{
	@Override
	void makeSound() {
		System.out.println("야옹~");
	}
}