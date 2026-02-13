package mainTest3;

import java.util.LinkedList;

class Customer {
	String name;
	int time;
	
	Customer(String name, int time){
		this.name = name;
		this.time = time;
	}
}

public class test16 {

	public static void main(String[] args) {
		LinkedList<Customer> customers = new LinkedList<>();
		customers.add(new Customer("Yuna", 6));
		customers.add(new Customer("Kwon", 10));
		customers.add(new Customer("Daeun", 3));
		
		System.out.println("5분 이상 대기 중인 고객:");
		for(Customer c : customers) {
			if(c.time >= 5) {
				System.out.println("- " + c.name + " (" + c.time +"분)");
			}
		}

	}

}
