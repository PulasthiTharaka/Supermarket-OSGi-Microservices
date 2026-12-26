package pharmacypublisher;

//Pharmacy Class

public class Pharmacy {
	public String medicineName;
	public double medicinePrice =0;


	public Pharmacy() {
		super();
	}

	public Pharmacy(String medicineName, double medicinePrice) {
		super();
		this.medicineName = medicineName;
		this.medicinePrice = medicinePrice;
		}
	
	public String getMedicineName() {
		return medicineName;
	}
	
	public void setMedicineName(String medicineName) {
		this.medicineName = medicineName;
	}
	
	public double getPrice() {
		return medicinePrice;
	}
	
	public void setMedicinePrice(double medicinePrice) {
		this.medicinePrice = medicinePrice;
	}

}
