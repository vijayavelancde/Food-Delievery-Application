package ZohoFoods;

import java.util.ArrayList;
import java.util.HashMap;

public class Restaurant {

    private int RestaurantID;
    private String RestaurantName;
    private String RestaurantLocation;
	private HashMap<Integer, HashMap<Integer,MenuItems>> MenuMap = new HashMap<>();
	
	Restaurant(int uniqueID, String Name, String Location, HashMap<Integer, HashMap<Integer,MenuItems>>  MenuMap){
		this.RestaurantID = uniqueID;
		this.RestaurantName = Name;
        this.RestaurantLocation = Location;
		this.MenuMap = MenuMap;
	}
	
	Restaurant(int uniqueID, String Name, String Location){
		this.RestaurantID = uniqueID;
		this.RestaurantName = Name;
		this.RestaurantLocation = Location;
	}
	
	public int getRestaurantId() {
		return RestaurantID;
	}
	
	public void setRestaurantId(int Id) {
		RestaurantID = Id;
	}
	
	public String getRestaurantName() {
		return RestaurantName;
	}
	
	public void setRestaurantName(String name) {
		RestaurantName = name;
	}
	
	public String getRestaurantLocation() {
		return RestaurantLocation;
	}
	
	public void setRestaurantLocation(String Location) {
		this.RestaurantLocation = Location;
	}
	
	public HashMap<Integer, HashMap<Integer,MenuItems>> getMenumapbyRestaurant(){
		return this.MenuMap;
	}
	
	public void showMenu() {
	    if (MenuMap.isEmpty()) {
	        System.out.println("No Menu Available");
	        return;
	    }

	    System.out.printf("%-10s | %-20s | %-15s |%-15s\n", "Item ID", "Item Name", "Item Count", "Item Price");
	    System.out.println("--------------------------------------");

	    for (HashMap<Integer, MenuItems> itemMap : MenuMap.values()) {
	        for (MenuItems item : itemMap.values()) {
	            System.out.printf("%-10s | %-20s | %-15s |%-15s\n", item.getItemID(), item.getItemName(), item.getItemCount(), item.getItemPrice());
	        }
	    }
	}

	
	}


	
	


