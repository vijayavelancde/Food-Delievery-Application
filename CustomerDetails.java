package ZohoFoods;

import java.util.ArrayList;
import java.util.HashMap;

public class CustomerDetails {
	
	private int customerID;
	private String customerName;
	private long customerPhone;
	private String customerAddress;
	private HashMap<Integer, HashMap<String,OrderInvoiceDetails>> OrderMap = new HashMap<>();;
	
	CustomerDetails(int customerID, String customerName, long customerPhone, String customerAddress, HashMap<Integer, HashMap<String,OrderInvoiceDetails>> OrderMap){
		this.customerID = customerID;
		this.customerName = customerName;
		this.customerPhone = customerPhone;
		this.customerAddress = customerAddress;
		this.OrderMap = OrderMap;
	}

	CustomerDetails(int customerID, String customerName, long customerPhone, String customerAddress){
		this.customerID = customerID;
		this.customerName = customerName;
		this.customerPhone = customerPhone;
		this.customerAddress = customerAddress;
	}
	
	CustomerDetails(){
		
	}
	
	public int getCustomerID() {
        return customerID;
    }

    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public long getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(long customerPhone) {
        this.customerPhone = customerPhone;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    
    public HashMap<Integer, HashMap<String,OrderInvoiceDetails>> getOrderSummary(){
    	return this.OrderMap;
    }
    
	
}
