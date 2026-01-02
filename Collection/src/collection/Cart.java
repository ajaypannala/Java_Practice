package collection;

import java.util.HashSet;

public class Cart{
		HashSet<Product> set=new HashSet<>();
		// TODO Auto-generated constructor stub
	public void addProduct(Product p) {
		set.add(p);
		
	}
	public void showCart() {
		double total=0;
		for(Product p:set) {
			System.out.println(p);
			total +=p.getPrice();		}
		System.out.println("Total price:"+total);
		
	}

}
