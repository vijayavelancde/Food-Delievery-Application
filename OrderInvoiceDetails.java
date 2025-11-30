package ZohoFoods;

import java.util.ArrayList;
import java.util.HashMap;

public class OrderInvoiceDetails {
	
	private String orderID;
	private ArrayList<OrderItemDetails> orderItemsDetails = new ArrayList<>();
	private int selectedTotalPrice;
    
      
	OrderInvoiceDetails(String orderID, int selectedTotalPrice,  ArrayList<OrderItemDetails> orderItemsDetails) {
         this.orderID = orderID;
         this.selectedTotalPrice = selectedTotalPrice;    
         this.orderItemsDetails = orderItemsDetails;
  }

	public String getOrderID() {
	    return orderID;
	}

	public void setOrderID(String orderID) {
	    this.orderID = orderID;
	}

	public int getSelectedTotalPrice() {
	    return selectedTotalPrice;
	}

	public void setSelectedTotalPrice(int selectedTotalPrice) {
	    this.selectedTotalPrice = selectedTotalPrice;
	}
	
	public ArrayList<OrderItemDetails> getOrderItemsDetails() {
	    return orderItemsDetails;
	}
	
	public void setOrderItemsDetails( ArrayList<OrderItemDetails> orderItemsDetails) {
	    this.orderItemsDetails = orderItemsDetails;
	}
	
	public static void displayInvoice(OrderInvoiceDetails obj) {
		ArrayList<OrderItemDetails> objList = obj.getOrderItemsDetails();
		int totalPrice = obj.getSelectedTotalPrice();
		String orderID =obj.getOrderID();
		System.out.println(orderID);
		System.out.println("--------------");
		System.out.printf("%-15s | %-12s | %-20s | %-15s\n", "Item ID", "Item Name", "Item Count", "Item Price");
        for(OrderItemDetails o : objList) {
        	System.out.printf("%-15s | %-12s | %-20s | %-15s\n", o.getSelectedItemID(), o.getSelectedItemName(), o.getSelectedItemCount(), o.getSelectedItemPrice());
        }
        System.out.println("  --------------------------------------------------------------");
        System.out.println("  Total Order Price : " + totalPrice);
        System.out.println("  --------------------------------------------------------------");
        
		
	}
	
	public static void displayOrderHistory(CustomerDetails obj) {
	    HashMap<Integer, HashMap<String, OrderInvoiceDetails>> OrderMap = obj.getOrderSummary();

	    if (OrderMap == null || OrderMap.isEmpty()) {
	        System.out.println("No Orders Available");
	        return;
	    }

	    for (Integer restaurantID : OrderMap.keySet()) {

	        System.out.println("\n======================================");
	        System.out.println("Restaurant ID : " + restaurantID);
	        System.out.println("======================================");

	        HashMap<String, OrderInvoiceDetails> orderMap = OrderMap.get(restaurantID);

	        for (String orderID : orderMap.keySet()) {

	            System.out.println("\n  Order ID : " + orderID);
	            System.out.println("  --------------------------------------------------------------");
	            System.out.printf("  %-10s %-20s %-12s %-12s\n",
	                    "ItemID", "ItemName", "Count", "Price");
	            System.out.println("  --------------------------------------------------------------");

	           
	            OrderInvoiceDetails orderinvoice = orderMap.get(orderID);
	            
	            ArrayList<OrderItemDetails> orderItem = orderinvoice.getOrderItemsDetails();
	            			            
	            int totalPrice = orderinvoice.getSelectedTotalPrice();

	            for (OrderItemDetails item : orderItem) {

	                System.out.printf("  %-10d %-20s %-12d %-12d\n",
	                        item.getSelectedItemID(),
	                        item.getSelectedItemName(),
	                        item.getSelectedItemCount(),
	                        item.getSelectedItemPrice()
	                        );
	            }

	            System.out.println("  --------------------------------------------------------------");
	            System.out.println("  Total Order Price : " + totalPrice);
	            System.out.println("  --------------------------------------------------------------");
	        }
	    }
	}

	
    
      
}
