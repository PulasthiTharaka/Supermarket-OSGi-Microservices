package bakerypublisher;

public class BakeryOrderList {

	private int orderNumber;
	private int quantity;
	
	//constructor
	public BakeryOrderList (int orderNumber, int quantity) {
		super();
		this.orderNumber = orderNumber;
		this.quantity = quantity;
	}

	//getters and setters
	public int getOrderNumber() {
		return orderNumber;
	}

	public void setOrderNumber(int orderNumber) {
		this.orderNumber = orderNumber;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	
	
}
