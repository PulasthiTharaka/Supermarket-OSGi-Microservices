package meatsandseafoodspublisher;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;
import java.util.Map.Entry;



public class Chicken extends MeatsAndSeafoodsList{

	Map<Integer , MeatsAndSeafoods> MeatsAndSeafoodsList = new HashMap<>();
	ArrayList<MeatsAndSeafoodsOrder> selectedList = new ArrayList();
	ArrayList<String> display = new ArrayList();
	MeatsAndSeafoods calcMeatsAndSeafoods = new MeatsAndSeafoods();
	
	Scanner sc = new Scanner(System.in);
	public int selectedMeatsAndSeafoods = 0;
	public int qty = 0;
	public double price = 0;
	public String addMore = null;
	public boolean check = true;
	public String option = null;
	
	@Override
	public void getList() {
		System.out.println("\n\nChicken Products\n \nNo \t Item \t\t\t\t\t\t\t\t\t\t Price");
		for (Entry<Integer, MeatsAndSeafoods> entry : MeatsAndSeafoodsList.entrySet()) {
			System.out.println(entry.getKey() +"\t " + entry.getValue().itemName + " \t " + entry.getValue().price + " LKR \t ");
		}
	}

	@Override
	public void orderItems() {
		System.out.print("\nDo you want to change the MeatsAndSeafoods Category Y/N : ");
		option = sc.next();
		
		while(!option.matches("[a-zA-Z]+")){
			System.out.println("\n****** Please Make sure to enter a valid Category number ******");
			System.out.print("\nDo you want to change the Grocery Category Y/N : ");
			option = sc.next();
		}
		
		if(option.equals("Y") || option.equals("y")) {
			MeatsAndSeafoodsPublish MeatsAndSeafoodsPublish = new MeatsAndSeafoodsPublishImpl();
			MeatsAndSeafoodsPublish.displayList();
		}else if(option.equals("N") || option.equals("n")) {
			while(check) {
				System.out.print("\nPlease Select the Item Category (make sure to enter the item code) : ");
				try {
					selectedMeatsAndSeafoods = sc.nextInt();
					getMeatAndSeafoodDetails();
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
						selectedList.clear();
						this.getList();
					}
					
				}catch(InputMismatchException e) {
					System.out.println("\n****** Please Make sure to enter a valid item code and re-enter the items ******");
					selectedList.clear();
					getList();
				}
			}
		}else {
			System.out.println("\n****** Please Make sure to enter a valid item code and re-enter the items ******");
			selectedList.clear();
		this.getList();
		}
		
	}

	@Override
	public void getMeatAndSeafoodDetails() {
		System.out.print("Please Enter the Quantity : ");
		try {
			qty = sc.nextInt();
		}catch(InputMismatchException e) {
			System.out.println("\n****** Please Make sure to enter a valid item code and re-enter the items ******");
			selectedList.clear();
			this.getList();
		}
	
		MeatsAndSeafoodsOrder order = new MeatsAndSeafoodsOrder(selectedMeatsAndSeafoods,qty);
	selectedList.add(order);
		
	}

	@Override
	public void calculatePrice() {
		double total = 0;
		int i = 0;

		for(MeatsAndSeafoodsOrder entry : selectedList) {
			if(MeatsAndSeafoodsList.containsKey(entry.orderNumber)) {
				 {
					total = MeatsAndSeafoodsList.get(entry.orderNumber).price * entry.quantity;
					setTotalPrice(total);
					i++;
					display.add(i +" : " + MeatsAndSeafoodsList.get(entry.orderNumber).itemName  + " x " + entry.quantity + " = " + getTotalPrice() + " LKR");
					price = price + total;
				
			}
		}
		this.display();
		
	}
		
	}

	@Override
	public void display() {
		Date dateobj = new Date();
		DateFormat date = new SimpleDateFormat("yyyy-MM-dd");
		String today = date.format(dateobj);
		
		System.out.println("\n");
		System.out.println("\t\t--------------------------------");
		System.out.println("\t\t****** Dillons Supermarket - Kaduwela *******\n\t\t\t   " + today + "\n");
		for(String dis : display) {
			System.out.println(dis);
		}
		System.out.println("\nNet Total = " + price + " LKR\n");
		
		
	}

	@Override
	public void addList() {
		MeatsAndSeafoods item1 = new MeatsAndSeafoods("Cysbro whole chicken      - 1.00 kg", 950.00);
		MeatsAndSeafoods item2 = new MeatsAndSeafoods("Thinnai Organic chicken   - 1.00 kg",1150.00);
		MeatsAndSeafoods item3 = new MeatsAndSeafoods("Prima whole chicken       - 1.00 kg", 950.00);
		MeatsAndSeafoods item4 = new MeatsAndSeafoods("Bairaha chicken wings     -   500 g", 550.00);
		MeatsAndSeafoods item5 = new MeatsAndSeafoods("Bairaha chicken Drumstick -   500 g", 650.00);
		MeatsAndSeafoods item6 = new MeatsAndSeafoods("Crisent chicken Meatballs -   500 g", 450.00);
		MeatsAndSeafoods item7 = new MeatsAndSeafoods("CIC Chicken Gizzard       -   500 g", 600.00);
		MeatsAndSeafoods item8 = new MeatsAndSeafoods("CIC Chicken Sausages      -   500 g", 750.00);
	
		MeatsAndSeafoodsList.put(1,item1);
		MeatsAndSeafoodsList.put(2,item2);
		MeatsAndSeafoodsList.put(3,item3);
		MeatsAndSeafoodsList.put(4,item4);
		MeatsAndSeafoodsList.put(5,item5);
		MeatsAndSeafoodsList.put(6,item6);
		MeatsAndSeafoodsList.put(7,item7);
		MeatsAndSeafoodsList.put(8,item8);
	
	}

}
