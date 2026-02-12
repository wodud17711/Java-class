package ch06;

class MyMath2{
	long a, b;
	
	MyMath2(long a, long b){
		this.a = a;
		this.b = b;
	}

	long add() {return a+b;}
	long sub() {return a-b;}
	long mul() {return a*b;}
	double div() {return a/(double)b;}
	
	static long add(long a, long b) {return a+b;}
	static long sub(long a, long b) {return a-b;}
	static long mul(long a, long b) {return a*b;}
	static double div(long a, long b) {return a / (double)b;}
}

  class Ex6_9 {

	public static void main(String[] args) {
		System.out.println(MyMath2.add(200L, 100L));
		System.out.println(MyMath2.sub(200L, 100L));
		System.out.println(MyMath2.mul(200L, 100L));
		System.out.println(MyMath2.div(200L, 100L));
		
		MyMath2 mm = new MyMath2(1000, 100);
		
		mm.a = 200L;
		mm.b = 100L;
		
		System.out.println(mm.add());
		System.out.println(mm.sub());
		System.out.println(mm.mul());
		System.out.println(mm.div());

	}

}
