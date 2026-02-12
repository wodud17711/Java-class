package mainTest2;

public class test03 {
	
	public static void makeSound(Animal2 a) {
		a.sound();
	}
	public static void main(String[] args) {
		makeSound(new Dog2());
		makeSound(new Cat2());

	}

}

class Animal2{
	void sound() {
		System.out.println("동물 소리");
	}
}

class Cat2 extends Animal2{
	void sound() {
		System.out.println("야옹~");
	}
}

class Dog2 extends Animal2{
	void sound() {
		System.out.println("멍멍!");
	}
}


	
