package pharmacypublisher;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;
import java.util.Map.Entry;

public class PersonalCare extends MedicineList {

	Map<Integer, Pharmacy> MedicineList = new HashMap<>();
	ArrayList<PharmacyOrder> selectedMedicineList = new ArrayList();
	ArrayList<String> showMedicine = new ArrayList();
	Pharmacy calculatePharmacy = new Pharmacy();
	
	Scanner sc = new Scanner (System.in);
	
	public int selectedMedicine = 0;
	public int quantity = 0;
	public double price = 0;
	public String addMore = null;
	public boolean check = true;
	public String options = null;

	@Override
	public void addMedicineType() {
		// Add Personal Care to the Array List
		Pharmacy personalCare1 = new Pharmacy("KN 95 Face Mask              ",60.00);
		Pharmacy personalCare2 = new Pharmacy("Face Mask                    ",20.00);
		Pharmacy personalCare3 = new Pharmacy("MediSafe Hand Sanitizer      ",350.00);
		Pharmacy personalCare4 = new Pharmacy("Cetaphil Oily Skin Cleanser  ",2230.00);
		Pharmacy personalCare5 = new Pharmacy("Hexidine Mouth wash          ",600.00);
		Pharmacy personalCare6 = new Pharmacy("Meditrina Rose Oil - 20ml    ",2300.00);
		Pharmacy personalCare7 = new Pharmacy("Axe Body Wash - 250ml        ",860.00);
		Pharmacy personalCare8 = new Pharmacy("Meditrina Body Lotion        ",1900.00);
		Pharmacy personalCare9 = new Pharmacy("Baby Cheramy Lotion          ",180.00);
		Pharmacy personalCare10 = new Pharmacy("Enchanteur Talc Charming    ",800.00);
		Pharmacy personalCare11 = new Pharmacy("Clogard Freshblast          ",165.00);
		Pharmacy personalCare12 = new Pharmacy("Baraka Foot Kio Cream - 60g ",800.00);
		
		MedicineList.put(1,personalCare1);
		MedicineList.put(2,personalCare2);
		MedicineList.put(3,personalCare3);
		MedicineList.put(4,personalCare4);
		MedicineList.put(5,personalCare5);
		MedicineList.put(6,personalCare6);
		MedicineList.put(7,personalCare7);
		MedicineList.put(8,personalCare8);
		MedicineList.put(9,personalCare9);
		MedicineList.put(10,personalCare10);
		MedicineList.put(11,personalCare11);
		MedicineList.put(12,personalCare12);

	}

	@Override
	public void getMedicineList() {
		// Display Personal Care
		System.out.println("\n\nPersonal Care \n \nNo \t Item \t\t\t\t\t\t\t\t Price");
		System.out.println("");
		for (Entry<Integer, Pharmacy> entry : MedicineList.entrySet()) {
			System.out.println(entry.getKey() +"\t" + entry.getValue().medicineName + "\t\t\t\t\t" + entry.getValue().medicinePrice + "LKR \t");
		
		}
	}

	@Override
	public void orderMedicine() {
		// Getting Inputs from the User
		System.out.print("\nDo you want to change the Medicine Category Y/N : ");
		options = sc.next();
		while(!options.matches("[a-zA-Z]+")) {
			System.out.println("\n****** Please Make sure to enter a valid Category number ******");
			System.out.println("\\nDo you want to change the Medicine Category Y/N : ");
			options = sc.next();
		}

		if(options.equals("Y") || options.equals("y")) {
			PharmacyPublish pharmacyPublish = new PharmacyPublisherImpl();
			pharmacyPublish.displayMedicine();
		}
		else if(options.equals("N") || options.equals("n")) {
			while(check) {
				System.out.println("\nPlease Select the Item Category (make sure to enter the item code) : ");
			
				try {
					selectedMedicine = sc.nextInt();
					getMedicineListDetails();
					System.out.println("\nDo you want more? (Y/N) : ");
					addMore = sc.next();
					
					while(!addMore.matches("[a-zA-Z]+")){
						System.out.println("\n****** Please Make sure to enter a valid item code ******");
						System.out.print("\nDo you want more (Y/N) : ");
						addMore = sc.next();
					}
					
					if(addMore.equals("Y") || addMore.equals("y")) {
						  
						check = true;
						  
					}else if(addMore.equals("N") || addMore.equals("n")) {
						  
						check = false;
					}else {
						System.out.println("\n****** Please Make sure to enter a valid item code and re-enter the items ******");
						selectedMedicineList.clear();
						this.getMedicineListDetails();
					}
					
				}
				
				catch(InputMismatchException e) {
					System.out.println("\n****** Please Make sure to enter a valid item code and re-enter the items ******");
					selectedMedicineList.clear();
					getMedicineListDetails();

				}
			}
		}else {
			System.out.println("\n****** Please Make sure to enter a valid item code and re-enter the items ******");
			selectedMedicineList.clear();
			this.getMedicineListDetails();
		}
	}

	@Override
	public void getMedicineListDetails() {
		//Fetch Medicine Details
		System.out.print("Please Enter the Quantity : ");
		try {
			quantity = sc.nextInt();
		}catch(InputMismatchException e) {
		
			System.out.println("\n****** Please Make sure to enter a valid item code and re-enter the items ******");
			selectedMedicineList.clear();
			this.getMedicineListDetails();
		}
		
		PharmacyOrder pharmacyOrder = new PharmacyOrder(selectedMedicine,quantity);
		selectedMedicineList.add(pharmacyOrder);
	}

	@Override
	public void calculatePrice() {
		// Calculate Total Price for Medicine
		
		double totalPrice = 0;
		int i = 0;
		
		for(PharmacyOrder entry : selectedMedicineList) {
			if(MedicineList.containsKey(entry.orderNo)) {
				 {
					totalPrice = MedicineList.get(entry.orderNo).medicinePrice * entry.qty;
					setTotalPrice(totalPrice);
					i++;
					showMedicine.add(i +" : " + MedicineList.get(entry.orderNo).medicineName  + " x " + entry.qty + " = " + getTotalPrice() + " LKR");
					price = price + totalPrice;
				
				 }
			}
		this.displayOutput();
		}

	}

	@Override
	public void displayOutput() {
		// display output
		Date dateobj = new Date();
		DateFormat date = new SimpleDateFormat("yyyy-MM-dd");
		String today = date.format(dateobj);
				
		System.out.println("\n");
		System.out.println("\t\t--------------------------------");
		System.out.println("\t\t****** Dillons Supermarket - Kaduwela *******\n\t\t\t   " + today + "\n");
		for(String dis : showMedicine) {
			System.out.println(dis);
		}
		System.out.println("\nNet Total = " + price + " LKR\n");
				

	}
}
