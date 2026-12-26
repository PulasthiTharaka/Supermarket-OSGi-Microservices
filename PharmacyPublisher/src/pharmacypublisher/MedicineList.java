package pharmacypublisher;

//Abstract Medicine List
public abstract class MedicineList {
	public String medicineType = null;
	public double totalPrice = 0;
	public abstract void addMedicineType(); //Add Medicine Type to the Array List
	public abstract void getMedicineList(); //Display Medicine List
	public abstract void orderMedicine(); //Get Inputs from the User
	public abstract void getMedicineListDetails(); //Get Medicine List Details
	public abstract void calculatePrice(); //Calculate the total Price
	public abstract void displayOutput(); //Displays the output
	
	public String getMedicineType() {
		return medicineType;
		
	}
	
	public double getTotalPrice() {
		return totalPrice;
		
	}
	
	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}
	 
}
