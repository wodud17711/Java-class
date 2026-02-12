package mainTest;

public class test09 {

	public static void main(String[] args) {
		Animal a1 = new Animal();
		Animal a2 = new Animal("고양이", 3);
		
		System.out.println("기본 동물: " +a1.species+", 나이: "+a1.age);
		System.out.println("사용자 지정 동물: " +a2.species+", 나이: "+a2.age);

	}

}

class Animal {
	String species;
	int age;

	public Animal() {
		this.species = "개";
		this.age = 3;
	}

	public Animal(String s, int a) {
		species = s;
		age = a;
	}
}