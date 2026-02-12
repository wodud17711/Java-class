package mainTest2;

public class test16 {

	public static void main(String[] args) {
		DeliveryMethod[] list = {new Bike(), new Truck(), new Drone()};
		
		for(DeliveryMethod d : list) {
			if(d instanceof Bike) {
				System.out.print("[오토바이] ");
			}else if(d instanceof Truck) {
				System.out.print("[트럭] ");
			}else if(d instanceof Drone) {
				System.out.print("[드론] ");
			}
			d.deliver();
		}
		
	}

}

interface DeliveryMethod {
	void deliver();
}

class Bike implements DeliveryMethod {
	public void deliver() {
		System.out.println("소형 물품을 빠르게 배송합니다.");
	}
}

class Truck implements DeliveryMethod {
	public void deliver() {
		System.out.println("대형 화물을 안전하게 배송합니다.");
	}
}

class Drone implements DeliveryMethod {
	public void deliver() {
		System.out.println("고층 건물로 무인 배송을 시작합니다.");
	}
}