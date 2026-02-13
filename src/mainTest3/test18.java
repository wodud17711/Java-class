package mainTest3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;

class Product implements Comparable<Product>{
	String name;
	int price;
	
	Product(String name, int price){
		this.name = name;
		this.price = price;
	}
	@Override
	public int compareTo(Product p) {
		int result = this.price - p.price;
		if(result == 0) {
			return -1;
		}else {
			return result;
		}
	}
}

public class test18 {

	public static void main(String[] args) {
		TreeSet<Product> list = new TreeSet<>();
		list.add(new Product("Milk", 2500));
		list.add(new Product("Bread", 1500));
		list.add(new Product("Cheese", 5000));
		
		List<Product> copyList = new ArrayList<>(list);
		
		Collections.sort(copyList);
		
		System.out.println("상품 목록 (가격 오름차순):");
		for(Product p : copyList) {
			System.out.println("- "+ p.name + " ("+ p.price+"원)");
		}

	}

}
