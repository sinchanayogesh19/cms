package nceh.cms;

import java.util.ArrayList;
import java.util.List;

public class CustomerMain implements cusoperation {
	static List<Customer> c=new ArrayList<>();
	
	public static void main(String[] args) {
		CustomerMain obj =new CustomerMain();
		obj.addcust();
		System.out.println(c);
	}

	@Override
	public void addcust() {
		Customer cus1 =new Customer(1, "Sinchana", "Kuvempunagara", "Hassan", "sinchu123@gmail.com", 956428631);
		Customer cus2 =new Customer(2, "Spoorthi", "Nidudi", "Hassan", "spoo123@gmail.com", 956428631);
		Customer cus3 =new Customer(3, "punyashree", "krnagara", "Hassan", "punya123@gmail.com", 956428631);
		CustomerMain obj =new CustomerMain();
		obj.c.add(cus1);
		obj.c.add(cus2);
		obj.c.add(cus3);
	}

	@Override
	public Customer search(long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Customer> display() {
		// TODO Auto-generated method stub
		return null;
	}

}
