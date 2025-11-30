package ZohoFoods;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Homepage {
	
	
	static {

	    HashMap<Integer, MenuItems> items1 = new HashMap<>();
	    items1.put(1, new MenuItems(1, "Dosa", 50, 20, true));
	    items1.put(2, new MenuItems(2, "Idly", 30, 25, true));
	    items1.put(3, new MenuItems(3, "Pongal", 45, 15, true));
	    HashMap<Integer, HashMap<Integer, MenuItems>> menuMap1 = new HashMap<>();
	    menuMap1.put(101, items1);
	    Restaurant r1 = new Restaurant(101, "A2B Veg Restaurant", "Chennai", menuMap1);

	    HashMap<Integer, MenuItems> items2 = new HashMap<>();
	    items2.put(1, new MenuItems(1, "Chicken Biryani", 180, 30, true));
	    items2.put(2, new MenuItems(2, "Mutton Biryani", 240, 20, true));
	    items2.put(3, new MenuItems(3, "Grill Chicken", 150, 15, true));
	    HashMap<Integer, HashMap<Integer, MenuItems>> menuMap2 = new HashMap<>();
	    menuMap2.put(102, items2);
	    Restaurant r2 = new Restaurant(102, "SS Hyderabad Biryani", "Bangalore", menuMap2);

	    HashMap<Integer, MenuItems> items3 = new HashMap<>();
	    items3.put(1, new MenuItems(1, "Veg Meals", 120, 40, true));
	    items3.put(2, new MenuItems(2, "Curd Rice", 50, 30, true));
	    items3.put(3, new MenuItems(3, "Sambar Rice", 60, 25, true));
	    HashMap<Integer, HashMap<Integer, MenuItems>> menuMap3 = new HashMap<>();
	    menuMap3.put(103, items3);
	    Restaurant r3 = new Restaurant(103, "Sangeetha Veg", "Coimbatore", menuMap3);

	    HashMap<Integer, MenuItems> items4 = new HashMap<>();
	    items4.put(1, new MenuItems(1, "Zinger Burger", 150, 40, true));
	    items4.put(2, new MenuItems(2, "French Fries", 80, 50, true));
	    items4.put(3, new MenuItems(3, "Crispy Chicken", 140, 30, true));
	    HashMap<Integer, HashMap<Integer, MenuItems>> menuMap4 = new HashMap<>();
	    menuMap4.put(104, items4);
	    Restaurant r4 = new Restaurant(104, "KFC", "Hyderabad", menuMap4);

	    HashMap<Integer, MenuItems> items5 = new HashMap<>();
	    items5.put(1, new MenuItems(1, "Margherita", 250, 15, true));
	    items5.put(2, new MenuItems(2, "Farm House", 350, 10, true));
	    items5.put(3, new MenuItems(3, "Pepsi", 60, 50, true));
	    HashMap<Integer, HashMap<Integer, MenuItems>> menuMap5 = new HashMap<>();
	    menuMap5.put(105, items5);
	    Restaurant r5 = new Restaurant(105, "Dominos Pizza", "Mumbai", menuMap5);

	    RestaurantManager.addRestaurant(101, r1);
	    RestaurantManager.addRestaurant(102, r2);
	    RestaurantManager.addRestaurant(103, r3);
	    RestaurantManager.addRestaurant(104, r4);
	    RestaurantManager.addRestaurant(105, r5);
	}
	


public static void main(String args[]) {
	
	while(true) {
		
	System.out.println("Welcome to Zoho Foods");
	System.out.println("Please choose either one of the option to proceed");
	System.out.println("1. Onboard new Restaurants");
	System.out.println("2. Edit existing restaurant details");
	System.out.println("3. Manage your restaurant menu");
	System.out.println("4. Looking for  tasty food within few minutes!");
	System.out.println("5. Order History");
	
	Scanner scanner = new Scanner(System.in);
	
	int choice = scanner.nextInt();
	
	if(choice == 1) {
		System.out.println("Hi admin, Glad to hear that we are onboarding new restaurants");
		System.out.println("Enter the restaurant ID");
		int ID = scanner.nextInt();
		scanner.nextLine();
		System.out.println("Enter the Restaurant name");
		String name = scanner.nextLine();
		System.out.println("Enter the Restaurant Location");
		String location = scanner.nextLine();
		Restaurant r1 = new Restaurant(ID, name, location);
		RestaurantManager.addRestaurant(ID, r1);
	}
	else if(choice == 2) {
		System.out.println("Hi Admin, please enter the Restaurant ID of the Restaurant that you would like to edit");
		int companyID = scanner.nextInt();
		System.out.println("Please choose either one of the option to proceed");
		System.out.println("1. Edit the Restaurant Name");
		System.out.println("2. Edit the Restaurant Location");
		int editchoice = scanner.nextInt();
		if(editchoice == 1) {
			System.out.println("Enter the New Restaurant Name");
			scanner.nextLine();
			String newName = scanner.nextLine();
			RestaurantManager.editRestaurantName(companyID, newName);
		}
		else if(editchoice == 2) {
			System.out.println("Enter the New Restaurant Location");
			String newLocation = scanner.nextLine();
			RestaurantManager.editRestaurantLocation(companyID, newLocation);
		}
		
	}
	
	else if(choice == 3) {
		
		boolean isavailable;
		System.out.println("Hi Restaurant Owner, please enter your preference to proceed further");
		System.out.println("1. Add new Menuitem");
		System.out.println("2. Edit existing Menuitem");
		System.out.println("3. Delete a Menuitem");
		int Menuchoice = scanner.nextInt();
		if(Menuchoice == 1) {
			
			System.out.println("Enter the company ID");
			int companyID = scanner.nextInt();
			ArrayList<MenuItems> menuItems = MenuItems.addMenuItems();
			Restaurant r1 = RestaurantManager.getRestaurantbyID(RestaurantManager.getRestaurantMap(), companyID);
			MenuManager.addMenu(menuItems, r1);
		}
		else if(Menuchoice == 2) {
			System.out.println("Enter the company ID");
			int companyID = scanner.nextInt();
			ArrayList<MenuItems> menuItems = MenuItems.addMenuItems();
			Restaurant r1 = RestaurantManager.getRestaurantbyID(RestaurantManager.getRestaurantMap(), companyID);
			MenuManager.updateMenu(menuItems, r1);
		}
		else if(Menuchoice == 3) {
			System.out.println("Enter the company ID");
			int companyID = scanner.nextInt();
			ArrayList<MenuItems> menuItems = MenuItems.addMenuItems();
			Restaurant r1 = RestaurantManager.getRestaurantbyID(RestaurantManager.getRestaurantMap(), companyID);
			MenuManager.deleteMenu(companyID, r1);
		}
	}
	
	else if(choice == 4) {
		    
		    System.out.println("Enter the Customer ID");
		    int customerID = scanner.nextInt();
		    scanner.nextLine();
		    CustomerDetails c1 = null;
		    
		    if(!CustomerManager.isAnExistingCustomer(customerID)) {
		    	System.out.println("Enter the Customer Name");
		    	String customerName = scanner.nextLine();
		    	System.out.println("Enter the Customer phone Number");
		    	long customerPhone = scanner.nextLong();
		    	scanner.nextLine();
		    	System.out.println("Enter the address");
		    	String customerAddress = scanner.nextLine();
		    	 c1 = new CustomerDetails(customerID, customerName, customerPhone, customerAddress);
		    	 CustomerManager.customerSignup(customerID, c1);
		    }
		
		    else {
		    c1 = CustomerManager.getCustomerByID(customerID);
		    }
		    
		    System.out.println("Available Restaurants:");
		    RestaurantManager.showAllRestaurants();

	        System.out.print("Enter restaurant ID to view menu : ");
	        int rid = scanner.nextInt();

	        Restaurant selected = RestaurantManager.getRestaurantbyID(RestaurantManager.getRestaurantMap(), rid);

	        if(selected == null){
	            System.out.println("Invalid restaurant ID");
	        }
	        else{
	            System.out.println("Menu's are below");
	            selected.showMenu();
	        }
	        
	        HashMap<Integer, HashMap<Integer, MenuItems>> RestaurantMap = selected.getMenumapbyRestaurant();
	        
	        
	        ArrayList<OrderItemDetails> o = CustomerOrderManagement.orderitemsSelection(rid,RestaurantMap,selected);
	        if(o != null) {
	 	    OrderInvoiceDetails obj = CustomerOrderManagement.invoiceGenerator(o);
	        CustomerOrderManagement.OrderSummaryAddition(obj, rid, c1);
	        OrderInvoiceDetails.displayInvoice(obj); 		
	       }
	        else {
	        	System.out.println("Invalid ID");
	        }
	}
	
	 else if(choice == 5) {
     	System.out.println("Enter the customerID");
     	int cID = scanner.nextInt();
     	CustomerDetails c2 = CustomerManager.getCustomerByID(cID);
     	OrderInvoiceDetails.displayOrderHistory(c2);
     	
     }
	}
	
}
	
}