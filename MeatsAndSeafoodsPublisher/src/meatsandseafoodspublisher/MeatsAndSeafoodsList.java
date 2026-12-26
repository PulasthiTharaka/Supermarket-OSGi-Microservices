package meatsandseafoodspublisher;

public abstract class MeatsAndSeafoodsList {
	
	public String categoryType = null;
	public double totalPrice = 0;
	public abstract void getList();//Display the Grocery List
	public abstract void orderItems();//get user inputs
	public abstract void getMeatAndSeafoodDetails();//fetch meal details
	public abstract void calculatePrice();//calculate the total price
	public abstract void display();//displays the output
	public abstract void addList();//add meals to the array list
	
	public String getCategoryType() {
		return categoryType;
		
	}
	
	public double getTotalPrice() {
		return totalPrice;
		
	}
	
	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}
}
