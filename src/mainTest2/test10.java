package mainTest2;

public class test10 {

	public static void main(String[] args) {
		Playable[] list = {new Violin(), new Flute()};
		
		for(Playable p : list) {
			p.play();
		}

	}

}

interface Playable{
	void play();
}

class Violin implements Playable{
	public void play() {
		System.out.println("바이올린을 켭니다.");
	}
}

class Flute implements Playable{
	public void play() {
		System.out.println("플루트를 붑니다.");
	}
}