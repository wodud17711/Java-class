//package ch06;
//
//public class Exercise6_5 {
//
//	public static void main(String[] args) {
//		Student s = new Student("홍길동", 1, 1, 100, 60, 76);
//		
//		System.out.println(s.info());
//
//	}
//
//}
//
//class Student {
//	String name;
//	int grade;
//	int ban;
//	int[] score;
//
//	Student(String n, int g, int b, int k, int e, int m) {
//		name = n;
//		grade = g;
//		ban = b;
//		score = new int[] {k, e, m};
//	}
//	
//	String info() {
//		int sum = 0; 
//		float avg = 0;
//		
//		for(int i=0; i<score.length; i++) {
//			sum += score[i];
//		}
//		avg = sum/score.length;
//		
//		String result = name + "," + grade +","+ban+","+score[0]+","+score[1]+","+score[2]+","+sum+","+avg;
//		return result;
//	}
//}
