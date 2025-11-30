package ZohoFoods;

import java.util.ArrayList;
import java.util.HashMap;

public class MenuManager { 
  
	public static void addMenu(ArrayList<MenuItems> menuItems, Restaurant obj) {

	    int restaurantID = obj.getRestaurantId();
	    HashMap<Integer, HashMap<Integer, MenuItems>> menuMap = obj.getMenumapbyRestaurant();

	    if (menuMap.containsKey(restaurantID)) {
	        System.out.println("Menu Already Exists, try Updating the Menu");
	        return;
	    }

	    HashMap<Integer, MenuItems> itemMap = new HashMap<>();
        if(!menuItems.isEmpty()) {
	    for (MenuItems item : menuItems) {
	        itemMap.put(item.getItemID(), item);
	    }
        }
	    menuMap.put(restaurantID, itemMap);

	    System.out.println("Menu Added Successfully");
	}

    
	public static void updateMenu(ArrayList<MenuItems> menuItems, Restaurant obj) {

	    int restaurantID = obj.getRestaurantId();
	    HashMap<Integer, HashMap<Integer, MenuItems>> menuMap = obj.getMenumapbyRestaurant();

	    if (!menuMap.containsKey(restaurantID)) {
	        System.out.println("Menu does not exist, try adding the Menu");
	        return;
	    }
	    
	    HashMap<Integer, MenuItems> itemMap = menuMap.get(restaurantID);
	    
	    for (MenuItems item : menuItems) {
	        itemMap.put(item.getItemID(), item);
	    }
	    System.out.println("Menu Updated Successfully");
	}
    
    
	 public static void deleteMenu(int companyID, Restaurant obj) {
	    	int restaurantID = obj.getRestaurantId();
	    	HashMap<Integer, HashMap<Integer, MenuItems>> Menumap = obj.getMenumapbyRestaurant();
	    	if(!Menumap.containsKey(restaurantID)) {
	    		System.out.println("Menu does not exist");
	    		return;
	    	}
	    	
	    	Menumap.remove(restaurantID);
	    	System.out.println("Menu Deleted Successfully");
	    	
	    }

}
