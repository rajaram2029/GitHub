package oops.level1.level2;

public class CustomerRunner {

	public static void main(String[] args) {
		Address homeaddress = new Address("line1","tuty","628103");
		Address workaddress = new Address("line2","tvn","627103");
		Customer customer = new Customer("raja", homeaddress,workaddress);
		//customer.setWorkaddress(workaddress);
		System.out.println(customer);
	}

}
