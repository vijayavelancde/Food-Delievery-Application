package ZohoFoods;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class MenuItems {
    
    private int itemID;
    private String itemName;
    private int itemPrice;
    private int itemCount;
    private boolean isItemAvailable;
    
   static Scanner scanner = new Scanner(System.in);
    
    MenuItems(int itemId, String itemName, int itemPrice, int itemCount, boolean isItemAvailable) {
        this.itemID = itemId;
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        this.itemCount = itemCount;
        this.isItemAvailable = isItemAvailable;
    }

   
    public int getItemID() {
        return itemID;
    }

    public void setItemID(int itemID) {
        this.itemID = itemID;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public int getItemPrice() {
        return itemPrice;
    }

    public void setItemPrice(int itemPrice) {
        this.itemPrice = itemPrice;
    }

    public int getItemCount() {
        return itemCount;
    }

    public void setItemCount(int itemCount) {
        this.itemCount = itemCount;
    }

    public boolean isItemAvailable() {
        return isItemAvailable;
    }

    public void setItemAvailable(boolean itemAvailable) {
        isItemAvailable = itemAvailable;
    }
    
    public boolean ItemAvailablebyItemCount(int itemcount) {
    	if(itemCount < itemcount) {
    		return false;
    	}
    	return true;
    }
    
    
    public static ArrayList<MenuItems> addMenuItems() {
    	boolean isavailable;
    	ArrayList<MenuItems> tempmenuItems = new ArrayList<>();
    	
    	while(true) {
		System.out.println("Enter the item ID");
		int itemID = scanner.nextInt();
		System.out.println("Enter the item Name");
		scanner.nextLine();
		String itemName = scanner.nextLine();
		System.out.println("Enter the item Count");
		int itemCount = scanner.nextInt();
		System.out.println("Enter the item Price");
		int itemPrice = scanner.nextInt();
		if(itemCount < 0) {
			 isavailable = false; 
		}
		else {
			 isavailable = true;
		}
		
		tempmenuItems.add(new MenuItems(itemID, itemName, itemCount, itemPrice, isavailable));
		System.out.println("Items Added Successfully");
		System.out.println("Would you like to add further items? Click 1 to add items and 0 to check out");
		int itemchoice = scanner.nextInt();
		if(itemchoice == 0) {
			break;
		}
    }
    	
    	return tempmenuItems;
    	
    }
    

    
}
