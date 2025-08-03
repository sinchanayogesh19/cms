package nceh.cms;

public class Customer {
	private long cusId;
	private String cusName;
	private String cusAddress;
	private String cusPlace;
	private String cusEmail;
	private long cusContact;
	
	public Customer(long cusId, String cusName, String cusAddress, String cusPlace, String cusEmail, long cusContact) {
		super();
		this.cusId = cusId;
		this.cusName = cusName;
		this.cusAddress = cusAddress;
		this.cusPlace = cusPlace;
		this.cusEmail = cusEmail;
		this.cusContact = cusContact;
	}

	@Override
	public String toString() {
		return "Customer [cusId=" + cusId + ", cusName=" + cusName + ", cusAddress=" + cusAddress + ", cusPlace="
				+ cusPlace + ", cusEmail=" + cusEmail + ", cusContact=" + cusContact + "]";
	}
	
}
