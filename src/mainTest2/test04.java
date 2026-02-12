package mainTest2;

public class test04 {

	public static void main(String[] args) {
		Animal3[] arr = new Animal3[2];
		arr[0] = new Bird();
		arr[1] = new Fish();

		for (int i = 0; i < arr.length; i++) {
			arr[i].move();
		}

	}

}

class Animal3 {
	void move() {
		System.out.println("동물이 움직입니다.");
	}
}

class Bird extends Animal3 {
	void move() {
		System.out.println("새가 날아갑니다.");
	}
}

class Fish extends Animal3 {
	void move() {
		System.out.println("물고기가 헤엄칩니다.");
	}
}