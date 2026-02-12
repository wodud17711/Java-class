package ch06;

public class my_2 {

	public static void main(String[] args) {
		Card2 cd1 = new Card2("Heart", '7');
		Card2 cd2 = new Card2("Spade", 'K');
		
		cd1.printCard();
		
		Card2.width = 50;
		Card2.height = 125;
		
		cd1.printCard();
		cd2.printCard();

	}

}

class Card2 {
// 인스턴스 변수
	String kind;
	char number;
	
	Card2(String k, char n){
		kind = k;
		number = n;
	}
// 클래스 변수	
	static int width = 100;
	static int height = 250;
// 메서드
	void printCard() {
		System.out.printf("%s %c (%d x %d)%n", kind, number, width, height);
	}
}