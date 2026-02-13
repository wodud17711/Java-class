package mainTest3;

import java.util.ArrayList;

class Student {
	String name;
	int grade;
	
	Student(String name, int grade){
		this.name = name;
		this.grade = grade;
	}
}

public class test15 {

	public static void main(String[] args) {
		ArrayList<Student> arr = new ArrayList<>();
		arr.add(new Student("Jiho", 3));
		arr.add(new Student("Mina", 3));
		arr.add(new Student("Soojin", 2));
		
		System.out.println("3학년 학생 목록:");

		for(Student s : arr) {
			if(s.grade == 3) {
				System.out.println("- " + s.name);
			}
		}

	}

}
