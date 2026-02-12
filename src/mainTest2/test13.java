package mainTest2;

public class test13 {

	public static void main(String[] args) {
		Person[] peaple = {
				new Student("민지"),
				new Teacher("지훈")
		};
		for(Person p : peaple) {
			if(p instanceof Student) {
				System.out.print("학생: ");
			}else if(p instanceof Teacher) {
				System.out.print("선생님: ");
			}
			p.info();
		}

	}

}

abstract class Person{
	String name;
	Person(String name){
		this.name = name;
	}
	public abstract void info();
}

class Student extends Person{
	Student(String name){
		super(name);
	}
	public void info() {
		System.out.println(name + " 학생입니다.");
	}
}

class Teacher extends Person {
	Teacher(String name){
		super(name);
	}
	public void info() {
		System.out.println(name + " 선생님입니다.");
	}
}