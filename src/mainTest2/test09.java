package mainTest2;

public class test09 {
	public static void work(Worker w) {
		w.dojob();
	}
	
	public static void main(String[] args) {
		work(new Farmer());
		work(new Engineer());

	}

}

abstract class Worker{
	public abstract void dojob();
}

class Farmer extends Worker{
	public void dojob() {
		System.out.println("농사를 짓습니다.");
	}
}

class Engineer extends Worker{
	public void dojob() {
		System.out.println("엔지니어링 작업을 수행합니다.");
	}
}