package nceh.cms;

import java.util.List;

public interface cusoperation{
	void addcust();
	Customer search(long id);
	List<Customer> display(); 
}
