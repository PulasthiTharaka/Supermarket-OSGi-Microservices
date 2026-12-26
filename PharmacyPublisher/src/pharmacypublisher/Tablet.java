package pharmacypublisher;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;


public class Tablet extends MedicineList {
	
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
		// Add Medicines to the Array List
		Pharmacy tablet1 = new Pharmacy("Cee Orange Tablet - 2Pcs      ",40.00);
		Pharmacy tablet2 = new Pharmacy("Panadol 500mg - 12Pcs         ",50.00);
		Pharmacy tablet3 = new Pharmacy("Xon Ce 500mg - 2Pcs           ",35.00);
		Pharmacy tablet4 = new Pharmacy("Cartisafe Forte 500mg - 30Pcs ",1400.00);
		Pharmacy tablet5 = new Pharmacy("Vitrite Complete - 30Pcs      ",1950.00);
		Pharmacy tablet6 = new Pharmacy("Carticare - 30Pcs             ",850.00);
		Pharmacy tablet7 = new Pharmacy("Wellman - 30Pcs               ",2720.00);
		
		MedicineList.put(1,tablet1);
		MedicineList.put(2,tablet2);
		MedicineList.put(3,tablet3);
		MedicineList.put(4,tablet4);
		MedicineList.put(5,tablet5);
		MedicineList.put(6,tablet6);
		MedicineList.put(7,tablet7);

	}

	@Override
	public void getMedicineList() {
		// Display Tablets
		System.out.println("\n\nTablets \n \nNo \tItem \t\t\t\t\t\t\t\t Price");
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
				System.out.print("\nPlease Select the Item Category (make sure to enter the item code) : ");
			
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
