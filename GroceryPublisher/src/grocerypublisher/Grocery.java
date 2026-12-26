package grocerypublisher;

public class Grocery {    //Grocery Class
	public String itemName;
	public double price = 0;
	
	public Grocery() {
		super();
	}
	
	public Grocery(String itemName, double price) {
		super();
		this.itemName = itemName;
		this.price = price;
		
	}
	
	public String getItemName() {
		return itemName;
	}
	
	public void setItemName(String itemName) {
		this.itemName=itemName;
	}
	
	public double getPrice() {
		return price;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}

}
