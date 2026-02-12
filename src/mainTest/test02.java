package mainTest;

public class test02 {

	public static void main(String[] args) {
		Person p = new Person();

		System.out.printf("이름: " + p.name + "%n나이: " + p.age + "%n");
	}

}

class Person {
	String name = "홍길동";
	int age = 25;
}
