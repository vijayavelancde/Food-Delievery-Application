package ZohoFoods;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import java.time.LocalDate;

public class CustomerOrderManagement {
    
	static int taxPercentage = 5;
	static int discountPercentage = 10;
	static ArrayList<OrderItemDetails> OrderSummary = new ArrayList<>();
	private final static ReentrantLock lock = new ReentrantLock();
	static int serialNumber = 101;
	
	static Scanner scanner = new Scanner(System.in);
	
	public static ArrayList<OrderItemDetails> orderitemsSelection(int restaurantID, HashMap<Integer, HashMap<Integer, MenuItems>> RestaurantMap, Restaurant obj) {
		lock.lock();
        try {
		ArrayList<OrderItemDetails> temporderSummary = new ArrayList<>();
		HashMap<Integer, MenuItems> Menumap = RestaurantMap.get(restaurantID);
 	 while(true) {
         System.out.println("Enter the Item ID");  
         int selectedItemID = scanner.nextInt();
         if (!Menumap.containsKey(selectedItemID)) {
             System.out.println("Invalid Item ID! Please enter a valid ID.");
             continue; 
         }
         System.out.println("Enter the Item count");
         int selectedItemcount = scanner.nextInt();
         scanner.nextLine();
 
        if(Menumap.get(selectedItemID).isItemAvailable() && Menumap.get(selectedItemID).ItemAvailablebyItemCount(selectedItemcount)) {
        	int itemCount = Menumap.get(selectedItemID).getItemCount();
        	int updatedCount = itemCount - selectedItemcount;
        	Menumap.get(selectedItemID).setItemCount(updatedCount);
        	if(updatedCount == 0) Menumap.get(selectedItemID).setItemAvailable(false);
        	 String selectedItemName = Menumap.get(selectedItemID).getItemName();
        	 int selectedItemprice = Menumap.get(selectedItemID).getItemPrice();
        	 OrderItemDetails o = new OrderItemDetails(selectedItemID, selectedItemName, selectedItemcount, selectedItemprice);
        	 System.out.println("Items added to the Cart");
     		 temporderSummary.add(o);
        }
        
        else if(!Menumap.get(selectedItemID).isItemAvailable()) {
        	System.out.println("Selected Item unavailable!");
        	
        }
        
        else if (!Menumap.get(selectedItemID).ItemAvailablebyItemCount(selectedItemcount)) {
            System.out.println("You cannot select more than the available count");
        }

        
        System.out.println("Enter 1 to select more items and 0 to stop");
        int itemchoice = scanner.nextInt();
        if(itemchoice == 0) {
        	break;
        }
        	
        obj.showMenu();
		}
	return temporderSummary;
        }finally {
        	lock.unlock();
        }
	}
	
	
   public static OrderInvoiceDetails invoiceGenerator(ArrayList<OrderItemDetails> OrderSummary) {
	   int totalPrice = 0;
	   String orderID = CustomerOrderManagement.orderIdGenerator();

	   for(OrderItemDetails price: OrderSummary) {
		   int itemTotal = price.getSelectedItemPrice() * price.getSelectedItemCount();
           totalPrice += itemTotal;
	   }
	   int Addedtaxamount = (totalPrice * taxPercentage) / 100;
	   int DeductedDiscountPercentage = (totalPrice * discountPercentage) / 100;
	   if(totalPrice > 1000) {
		   totalPrice -= DeductedDiscountPercentage;
	   }
	   totalPrice += Addedtaxamount;
	   OrderInvoiceDetails invoice = new OrderInvoiceDetails(orderID,totalPrice,OrderSummary);
	   System.out.println("Invoice Generated Successfully");
	   return invoice;
   }
   
   public static void OrderSummaryAddition(OrderInvoiceDetails obj, int restaurantID,  CustomerDetails customerObj) {
	   String orderID = obj.getOrderID();
	   ArrayList<OrderItemDetails> itemList = obj.getOrderItemsDetails();
	   HashMap<Integer,HashMap<String,OrderInvoiceDetails>> orderSummary = customerObj.getOrderSummary();
	   orderSummary.computeIfAbsent(restaurantID, key -> new HashMap<>()).put(orderID, obj);
	   
   }
	
	
   private static String orderIdGenerator() {
		LocalDate today = LocalDate.now();
		String temp = "" + serialNumber;
		String orderID = today.toString() + " - " + temp;
		serialNumber++;
		return orderID;
	}
   
}
