package mainTest;

public class test16 {

	public static void main(String[] args) {
		Person3 Alice = new Person3("Alice");
		Person3 Bob = new Person3("Bob", 25);
		
		Alice.display();
		Bob.display();

	}

}

class Person3{
	String name;
	int age;
	
	Person3(String name){
		this(name, 0);
	}
	
	Person3(String name, int age){
		this.name = name;
		this.age = age;
	}
	
	void display() {
		System.out.printf("이름: %s, 나이: %d%n",name, age);
	}
}