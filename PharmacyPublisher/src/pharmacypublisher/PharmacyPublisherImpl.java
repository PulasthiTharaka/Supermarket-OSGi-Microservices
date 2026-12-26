package pharmacypublisher;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

public class PharmacyPublisherImpl implements PharmacyPublish{
	
	public static int medicineType = 0;
	ArrayList<String> medicine = new ArrayList();

	@Override
	public void displayMedicine() {
		// Display Medicine Details
		medicine.clear();
		this.addMedicine();
		System.out.println("\n      ****  Welcome to the Dillons Supermarket Pharmacy Section  **** \n            --------------------------------------------------- \n");
		System.out.println("Shop By Medicine Category");
		
		for (int i=0; i<medicine.size(); i++) {
			System.out.println(medicine.get(i));
		}
		
		Scanner sc = new Scanner(System.in);
		System.out.print("\nPlease Select the Medicine Category (make sure to enter the category no) : ");
		
		try {
			medicineType = sc.nextInt();
		}
		
		catch(InputMismatchException e) {
			System.out.println("\n********* Please Make Sure to enter a vaild category number *********");
			this.displayMedicine();
		}
		
		switch(medicineType) {
			//Creating Objects for Tablets
			case 1: MedicineList medicineType1 = new Tablet();
									medicineType1.addMedicineType();
									medicineType1.getMedicineList();
									medicineType1.orderMedicine();
									medicineType1.calculatePrice();
									break;
									
			//Creating Objects for Syrup						
			case 2 : MedicineList medicineType2 = new Syrup();
									medicineType2.addMedicineType();
									medicineType2.getMedicineList();
									medicineType2.orderMedicine();
									medicineType2.calculatePrice();
									break;
									
			//Creating Objects for First Aids						
			case 3 : MedicineList medicineType3 = new First_Aid();
									medicineType3.addMedicineType();
									medicineType3.getMedicineList();
									medicineType3.orderMedicine();
									medicineType3.calculatePrice();
									break;
									
			//Creating Objects for Personal Care						
			case 4 : MedicineList medicineType4 = new PersonalCare();
									medicineType4.addMedicineType();
									medicineType4.getMedicineList();
									medicineType4.orderMedicine();
									medicineType4.calculatePrice();
									break;
			
			//Creating Objects for Supplement						
			case 5 : MedicineList medicineType5 = new HealthDevices();
									medicineType5.addMedicineType();
									medicineType5.getMedicineList();
									medicineType5.orderMedicine();
									medicineType5.calculatePrice();
									break;
									
			default :
				System.out.println("\n****** Please Make sure to enter a valid item number ******");
				this.displayMedicine();
		}
	}

	
	@Override
	public void addMedicine() {
		// Add Medicine Types to the Array List
		medicine.add("\nNo \t Medicine Type \n");
		medicine.add("1 \t Tablet");
		medicine.add("2 \t Syrup");
		medicine.add("3 \t First Aid");
		medicine.add("4 \t Personal Care");
		medicine.add("5 \t Health Devices");
		
	}
}
	
