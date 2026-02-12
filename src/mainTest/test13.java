package mainTest;

public class test13 {

	public static void main(String[] args) {
		
		Animal2 dog = new Dog2();
		
		dog.makeSound();

	}

}

class Animal2{
	String name;
	
	Animal2(String name){
		this.name = name;
	}
	
	void makeSound() {
		System.out.println("소리를 냅니다.");
	}
	
	@Override
	public String toString() {
		return this.name;
	}
}

class Dog2 extends Animal2{
	
	Dog2(){
		super("강아지");
	}
	
	@Override
	void makeSound() {
		System.out.println(this+": 멍멍!");
	}
}