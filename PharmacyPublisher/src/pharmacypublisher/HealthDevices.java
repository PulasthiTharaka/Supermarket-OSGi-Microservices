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

public class HealthDevices extends MedicineList {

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
		// Add Health Devices to the Array List
		Pharmacy healthDevice1 = new Pharmacy("OMRON Blood Pressure          ",8000.00);
		Pharmacy healthDevice2 = new Pharmacy("Infrared Forehead             ",10000.00);
		Pharmacy healthDevice3 = new Pharmacy("Novo Pen 4 - Insulin Pen      ",1900.00);
		Pharmacy healthDevice4 = new Pharmacy("Cartisafe Forte 500mg - 30Pcs ",1400.00);
		Pharmacy healthDevice5 = new Pharmacy("Electric Steam Inhaler        ",3300.00);
		Pharmacy healthDevice6 = new Pharmacy("OMRON Ear Thermometer         ",7000.00);
		Pharmacy healthDevice7 = new Pharmacy("OMRON Digital Thermometer     ",1150.00);
		Pharmacy healthDevice8 = new Pharmacy("Blood Checker                 ",3430.00);
		Pharmacy healthDevice9 = new Pharmacy("Electric Nerve Simulator      ",14500.00);
		Pharmacy healthDevice10 = new Pharmacy("Scale Meter                  ",3700.00);
		
		MedicineList.put(1,healthDevice1);
		MedicineList.put(2,healthDevice2);
		MedicineList.put(3,healthDevice3);
		MedicineList.put(4,healthDevice4);
		MedicineList.put(5,healthDevice5);
		MedicineList.put(6,healthDevice6);
		MedicineList.put(7,healthDevice7);
		MedicineList.put(8,healthDevice8);
		MedicineList.put(9,healthDevice9);
		MedicineList.put(10,healthDevice10);

	}

	@Override
	public void getMedicineList() {
		// Display Health Devices
		System.out.println("\n\nHealth Devices \n \nNo \t Item \t\t\t\t\t\t\t\t Price");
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
			System.out.println("\nDo you want to change the Medicine Category Y/N : ");
			options = sc.next();
		}

		if(options.equals("Y") || options.equals("y")) {
			PharmacyPublish pharmacyPublish = new PharmacyPublisherImpl();
			pharmacyPublish.displayMedicine();
		}
		else if(options.equals("N") || options.equals("n")) {
			while(check) {
				System.out.print("\nPlease Select the Item (make sure to enter the item code) : ");
			
				try {
					selectedMedicine = sc.nextInt();
					getMedicineListDetails();
					System.out.print("\nDo you want more? (Y/N) : ");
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
