package project6;


class Customer{
	private String CustomerName;
	private long contactNumber;
	private String address;
	
	
	public Customer(String CustomerName,long contactNumber,String address) {
		this.CustomerName = CustomerName;
		this.contactNumber = contactNumber;
		this.address = address;
		
	}
	
	public void Tester() {
		System.out.println("Customer Name :"+CustomerName);
		System.out.println("Contact Number :"+  contactNumber);
		System.out.println("Addres :" +  address);
	}
}

public class CustomerDetails {

	public static void main(String[] args) {
		System.out.println("Displaying customer details");
		Customer C = new Customer("charu",3569600,"kethanur");
		C.Tester();
	}

}
