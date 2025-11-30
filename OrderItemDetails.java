package ZohoFoods;

public class OrderItemDetails {
  
	private int selectedItemID;
	private String selectedItemName;
	private int selectedItemCount;
	private int selectedItemPrice;
	
	OrderItemDetails(int selectedItemID, String selectedItemName, int selectedItemCount, int selectedItemPrice){
		this.selectedItemID = selectedItemID;
		this.selectedItemName = selectedItemName;
		this.selectedItemCount = selectedItemCount;
		this.selectedItemPrice = selectedItemPrice;
	}
	
	public int getSelectedItemID() {
	    return selectedItemID;
	}

	public void setSelectedItemID(int selectedItemID) {
	    this.selectedItemID = selectedItemID;
	}

	public String getSelectedItemName() {
	    return selectedItemName;
	}

	public void setSelectedItemName(String selectedItemName) {
	    this.selectedItemName = selectedItemName;
	}

	public int getSelectedItemCount() {
	    return selectedItemCount;
	}

	public void setSelectedItemCount(int selectedItemCount) {
	    this.selectedItemCount = selectedItemCount;
	}

	public int getSelectedItemPrice() {
	    return selectedItemPrice;
	}

	public void setSelectedItemPrice(int selectedItemPrice) {
	    this.selectedItemPrice = selectedItemPrice;
	}

    	
}
