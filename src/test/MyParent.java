package test;

public class MyParent{
	
	private int prv; //같은 클래스에서만 접근 가능
	int dft; //같은 패키지내에서 접근 가능
	protected int prt; //같은 패키지 + 자손 (다른 패키지)
	public int pub; //접근 제한 없음


	public void printMember() {
		System.out.println(prv);
		System.out.println(dft);
		System.out.println(prt);
		System.out.println(pub);
	}
	
}

class MyParent2 {

	public static void main(String[] args) {
		MyParent p = new MyParent();
		
//		System.out.println(p.prv);
		System.out.println(p.dft);
		System.out.println(p.prt);
		System.out.println(p.pub);

	}

}
