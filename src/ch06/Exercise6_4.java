package ch06;

public class Exercise6_4 {

	public static void main(String[] args) {
		Student s = new Student("홍길동",1,1,100,60,76);
		Student a = new Student();
		
		System.out.println("이름: " + s.name);
		System.out.println("총점: " + s.getTotal() + "점");
		System.out.println("평균: " + s.getAverage() + "점");

	}

}

class Student {
	String name;
	int ban;
	int no;
	int kor;
	int eng;
	int math;
	
	Student(){}
	
	Student(String name, int ban, int no, int kor, int eng, int math){
		this.name = name;
		this.ban = ban;
		this.no = no;
		this.kor = kor;
		this.eng = eng;
		this.math = math;
	}

	int getTotal() {
		return kor + eng + math;
	}

	float getAverage() {
		return (Math.round(getTotal() / (float)3 * 10) / 10.0f);
	}
}