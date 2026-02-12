package mainTest2;

public class test07 {

	public static void main(String[] args) {
		Animal5 a1 = new Dog5();
		Animal5 a2 = new Cat5();

		a1.makeSound();
		a2.makeSound();
		
	}

}

abstract class Animal5{
	public abstract void makeSound();
}

class Dog5 extends Animal5{
	@Override
	public void makeSound() {
		System.out.println("멍멍!");
	}
}

class Cat5 extends Animal5{
	@Override
	public void makeSound() {
		System.out.println("야옹~");
	}
}