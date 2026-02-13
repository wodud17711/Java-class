package mainTest3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

abstract class Unit {
	String name;
	int hp;
	
	Unit(String name, int hp){
		this.name = name;
		this.hp = hp;
	}
	
	abstract void attack();
	
	void status() {
		System.out.println("- "+ name + " (체력: " + hp +")");
	}
	
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof Unit) {
			Unit tmp = (Unit)obj;
			return this.name.equals(tmp.name);
		}else {
			return false;
		}
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(name  );
	}
	
	
}

class Warrior extends Unit{
	Warrior(){
		super("Warrior", 100);
	}
	@Override
	void attack() {
		System.out.println(name + "가 검으로 공격합니다!");
	}
}

class Mage extends Unit{
	Mage(){
		super("Mage", 70);
	}
	@Override
	void attack() {
		System.out.println(name + "가 마법을 시전합니다!");
	}
}

class Archer extends Unit{
	Archer(){
		super("Archer", 80);
	}
	@Override
	void attack() {
		System.out.println(name + "가 활을 쏩니다!");
	}
}

public class test19 {

	public static void main(String[] args) {
		HashSet<Unit> units = new HashSet<>();
		units.add(new Warrior());
		units.add(new Mage());
		units.add(new Archer());
		
		Iterator<Unit> it = units.iterator();
		List<Unit> listRed = new ArrayList<>();
		List<Unit> listBlue = new ArrayList<>();
		
		while(it.hasNext()) {
			Unit u = it.next();
			if(u.name.equals("Warrior")) {
				listRed.add(u);
			}else if(u.name.equals("Mage")) {
				listRed.add(u);
			}else if(u.name.equals("Archer")) {
				listBlue.add(u);
			}
		}
		
		HashMap<String, List<Unit>> side = new HashMap<>();
		side.put("Red", listRed);
		side.put("Blue", listBlue);
		
		System.out.println("[현재 진영별 유닛 목록]");
		
		for(String s : side.keySet()) {
			System.out.println("진영: "+ s);
			for(Unit u : side.get(s)) {
				u.status();
			}
			System.out.println();
		}
		
		System.out.println("[전투 개시!]");
		for(Unit u : units) {
			u.attack();
		}
	}

}
