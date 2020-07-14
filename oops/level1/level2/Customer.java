package oops.level1.level2;

public class Customer {
	//state
	private String name;
	private Address homeaddress;
	private Address workaddress;
	
	public Customer(String name, Address homeaddress, Address workaddress) {
		this.name=name;
		this.homeaddress=homeaddress;
		this.workaddress=workaddress;
	}
	
	
	public Address getHomeAddress() {
		return homeaddress;
	}
	public void setHomeAddress(Address homeaddress) {
		this.homeaddress = homeaddress;
	}
	public Address getWorkaddress() {
		return workaddress;
	}
	
	public void setWorkaddress(Address workaddress) {
		this.workaddress = workaddress;
	}


	public String toString() {
		return String.format("name=[%s] HomeAddress=[%s] Workaddress=[%s]" ,name,homeaddress,workaddress );
	}
	
}
