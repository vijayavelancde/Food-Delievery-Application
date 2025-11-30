package ZohoFoods;

import java.util.HashMap;

public class RestaurantManager {

	private static HashMap<Integer,Restaurant> RestaurantMap = new HashMap<>();
	
	public static void addRestaurant(int companyID, Restaurant obj) {
		if(RestaurantMap.containsKey(companyID)) {
			System.out.println("Restaurant Already Exists");
			return;
		}
		
		RestaurantMap.put(companyID, obj);
		System.out.println("Restaurant Added Successfully");
	}
	
	public static Restaurant getRestaurantbyID(HashMap<Integer,Restaurant> RestaurantMap, int companyID) {
		return RestaurantMap.get(companyID);
	}
	
	public static HashMap<Integer,Restaurant> getRestaurantMap(){
		return RestaurantMap;
	}
	
	public static void deleteRestaurant(int companyID) {
		if(!RestaurantMap.containsKey(companyID)) {
			System.out.println("Restaurant does not exists");
			return;
		}
		
		RestaurantMap.remove(companyID);
		System.out.println("Restaurant Deleted Successfully");
	}
	
	public static void editRestaurantName(int companyID, String name) {
		if(!RestaurantMap.containsKey(companyID)) {
			System.out.println("Restaurant does not exists");
			return;
		}
		
		Restaurant obj = RestaurantMap.get(companyID);
		obj.setRestaurantName(name); 
		System.out.println("Restaurant Name updated Successfully");
	}
	
	public static void editRestaurantLocation(int companyID, String LocationName) {
		if(!RestaurantMap.containsKey(companyID)) {
			System.out.println("Restaurant does not exists");
			return;
		}
		
		Restaurant obj = RestaurantMap.get(companyID);
		obj.setRestaurantLocation(LocationName); 
		System.out.println("Restaurant Location Name updated Successfully");
	}
	
	public static void showAllRestaurants() {
	    if (RestaurantMap.isEmpty()) {
	        System.out.println("No restaurants available");
	        return;
	    }

	    System.out.printf("%-15s | %-25s | \n", "Restaurant ID", "Restaurant Name");
	    System.out.println("--------------------------------------------------------------------------");

	    for (Restaurant r : RestaurantMap.values()) {
	        System.out.printf("%-15d | %-25s\n",
	                r.getRestaurantId(),
	                r.getRestaurantName());
	    }
	}

	
}
