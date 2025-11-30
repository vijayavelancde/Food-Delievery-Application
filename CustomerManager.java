package ZohoFoods;

import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

public class CustomerManager {

    static HashMap<Integer, CustomerDetails> CustomerMap = new HashMap<>();
    private static final ReentrantLock customerLock = new ReentrantLock();


    public static void customerSignup(int customerID, CustomerDetails customer) {
    	customerLock.lock();
        try {
    	if (CustomerMap.containsKey(customerID)) {
            System.out.println("Customer Already Exists");
            return;
        }
        CustomerMap.put(customerID, customer);
        System.out.println("Customer Registered Successfully");
    }
    finally {
        customerLock.unlock();
    }
    }
    public static boolean isAnExistingCustomer(int customerID) {
    	customerLock.lock();
        try { 
    	if (!CustomerMap.containsKey(customerID)) {
    		  return false;
    	  }
    	  return true;
        }
    	  finally {
    	        customerLock.unlock();
    	    }
    }

    public static CustomerDetails getCustomerByID(int customerID) {
        return CustomerMap.get(customerID);
    }

    public static void deleteCustomer(int customerID) {
    	customerLock.lock();
        try { 
        if (!CustomerMap.containsKey(customerID)) {
            System.out.println("Customer Does Not Exist");
            return;
        }
        CustomerMap.remove(customerID);
        System.out.println("Customer Deleted Successfully");
        }
  	  finally {
  	        customerLock.unlock();
  	    }
    }

    public static void editCustomerName(int customerID, String name) {
    	customerLock.lock();
        try {
        if (!CustomerMap.containsKey(customerID)) {
            System.out.println("Customer Does Not Exist");
            return;
        }
        CustomerDetails obj = CustomerMap.get(customerID);
        obj.setCustomerName(name);
        System.out.println("Customer Name Updated Successfully");
        }
    	  finally {
    	        customerLock.unlock();
    	    }
    }

    public static void editCustomerPhone(int customerID, int phone) {
    	customerLock.lock();
        try {
        if (!CustomerMap.containsKey(customerID)) {
            System.out.println("Customer Does Not Exist");
            return;
        }
        CustomerDetails obj = CustomerMap.get(customerID);
        obj.setCustomerPhone(phone);
        System.out.println("Customer Phone Updated Successfully");
        }
  	  finally {
  	        customerLock.unlock();
  	    }
    }

    public static void editCustomerAddress(int customerID, String address) {
    	customerLock.lock();
        try {
        if (!CustomerMap.containsKey(customerID)) {
            System.out.println("Customer Does Not Exist");
            return;
        }
        CustomerDetails obj = CustomerMap.get(customerID);
        obj.setCustomerAddress(address);
        System.out.println("Customer Address Updated Successfully");
        }
    	  finally {
    	        customerLock.unlock();
    	    }
    }
}
