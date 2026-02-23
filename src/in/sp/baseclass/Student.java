package in.sp.baseclass;

public class Student {
	private int id;
	private String name;
	private Address address;
	
	public void setId(int id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	
	public void display() {
		System.out.println("Student [id=" + id + ", name=" + name + ", address=" + address + "]");
	}
}
