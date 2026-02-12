package mainTest;

public class test03 {

	public static void main(String[] args) {
		Book b = new Book();
		
		System.out.printf("책 제목: "+b.title+"%n저자: "+b.author+"%n가격: "+b.price+"원%n");

	}

}

class Book{
	String title = "해리포터";
	String author = "J.K. 롤링";
	int price = 15000;
}