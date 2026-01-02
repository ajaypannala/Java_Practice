package collection;

public class ShoppingCartSystem {

	public static void main(String[] args) {
		Product p1=new Product(101,"Redmi",10000);
		Product p2=new Product(102,"OnePlus",25000);
		Cart c=new Cart() ;
			c.addProduct(p1);
			c.addProduct(p2);
			c.showCart();
		
	
		// TODO Auto-generated method stub

	}

}
