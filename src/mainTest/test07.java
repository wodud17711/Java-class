package mainTest;

public class test07 {

	public static void main(String[] args) {
		Person1 p = new Person1();

		p.setName("홍길동");
		p.setAge(30);

		System.out.println("이름: " + p.getName());
		System.out.println("나이: " + p.getAge());

	}

}

class Person1 {
	private String name;
	int age;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
}
