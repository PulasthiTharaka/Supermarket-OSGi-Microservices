package meatsandseafoodspublisher;

public class MeatsAndSeafoods {

	public String itemName;
	public double price = 0;
	
	public MeatsAndSeafoods() {
		super();
	}
	
	public MeatsAndSeafoods(String itemName, double price) {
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
