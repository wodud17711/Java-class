package mainTest2;

public class test17 {

	public static void main(String[] args) {
		GameCharacter[] list = {new Warrior(), new Archer(), new Mage()};
		for(GameCharacter g : list) {
			g.battle();
		}
		
	}

}

abstract class GameCharacter {
	abstract void ready();
	abstract void attack();
	void battle() {
		if(this instanceof Warrior) {
			System.out.print("[전사] ");
		}else if(this instanceof Archer){
			System.out.print("[궁수] ");
		}else if(this instanceof Mage){
			System.out.print("[마법사] ");
		}
		ready();
		if(this instanceof Warrior) {
			System.out.print("[전사] ");
		}else if(this instanceof Archer){
			System.out.print("[궁수] ");
		}else if(this instanceof Mage){
			System.out.print("[마법사] ");
		}
		attack();
		System.out.println();
	}
}

class Warrior extends GameCharacter {
	void ready() {
		System.out.println("갑옷을 고쳐 입습니다.");
	}
	void attack() {
		System.out.println("검으로 베기를 시전합니다.");
	}
}

class Archer extends GameCharacter {
	void ready() {
		System.out.println("활시위를 당깁니다.");
	}
	void attack() {
		System.out.println("화살을 정확히 발사합니다.");
	}
}

class Mage extends GameCharacter {
	void ready() {
		System.out.println("주문서를 꺼냅니다.");
	}
	void attack() {
		System.out.println("파이어볼을 발사합니다.");
	}
}