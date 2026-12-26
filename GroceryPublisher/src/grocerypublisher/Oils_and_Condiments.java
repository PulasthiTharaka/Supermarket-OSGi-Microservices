package grocerypublisher;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

public class Oils_and_Condiments extends List {

	Map<Integer , Grocery> GroceryList = new HashMap<>();
	ArrayList<Order> selectedList = new ArrayList();
	ArrayList<String> display = new ArrayList();
	Grocery calcGrocery = new Grocery();
	
	Scanner sc = new Scanner(System.in);
	public int selectedGrocery = 0;
	public int qty = 0;
	public double price = 0;
	public String addMore = null;
	public boolean check = true;
	public String option = null;
	
	@Override
	public void getList() {
		// Display the Oil and Sauce Items
		System.out.println("\n\n                 ***************** Oils and Condiments *******************\n\n \nNo \t\t Item \t\t\t\t\t\t\t Price\n");
		for (Entry<Integer, Grocery> entry : GroceryList.entrySet()) {
			System.out.println(entry.getKey() +"\t\t " + entry.getValue().itemName + " \t\t " + entry.getValue().price + "   LKR \t ");
			
		}
	}

	@Override
	public void orderItems() {
		// Get user inputs
		System.out.print("\nDo you want to change the Grocery Category Y/N : ");
		option = sc.next();
		while(!option.matches("[a-zA-Z]+")){
			System.out.println("\n****** Please Make sure to enter a valid Category number ******");
			System.out.print("\nDo you want to change the Grocery Category Y/N : ");
			option = sc.next();

	}
		
	
		if(option.equals("Y") || option.equals("y")) {
			GroceryPublish groceryPublish = new GroceryPublishImpl();
			groceryPublish.displayList();
		}else if(option.equals("N") || option.equals("n")) {
			while(check) {
				System.out.print("\nPlease Select the Item Category (make sure to enter the item code) : ");
				try {
					selectedGrocery = sc.nextInt();
					getGroceryDetails();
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
	public void getGroceryDetails() {
		// fetch grocery details
		System.out.print("Please Enter the Quantity : ");
		try {
			qty = sc.nextInt();
		}catch(InputMismatchException e) {
			System.out.println("\n****** Please Make sure to enter a valid item code and re-enter the items ******");
			selectedList.clear();
			this.getList();
		}
	
	Order order = new Order(selectedGrocery,qty);
	selectedList.add(order);


	}

	@Override
	public void calculatePrice() {
		// calculate total price
		double total = 0;
		int i = 0;

		for(Order entry : selectedList) {
			if(GroceryList.containsKey(entry.orderNumber)) {
				 {
					total = GroceryList.get(entry.orderNumber).price * entry.quantity;
					setTotalPrice(total);
					i++;
					display.add(i +" : " + GroceryList.get(entry.orderNumber).itemName  + " x " + entry.quantity + " = " + getTotalPrice() + " LKR");
					price = price + total;
				
			}
		}
		this.display();
		
	}
	}

	@Override
	public void display() {
		// display output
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
        System.out.println("\nPress 1 to continue or 0 to exit .........\n");
		
		String no = null;
		Scanner scannerObj = new Scanner(System.in);
		no = scannerObj.next();
		if(no.equals("0")) 
		{
			System.exit(0);
		}
		

	}

	@Override
	public void addList() {
		// add meals to the array list
		Grocery item1 = new Grocery("Marina Cooking Oil - 500,00 ml                               ",500.00 );
		Grocery item2 = new Grocery("Marina Cooking Oil - 1.00 l                                  ",980.00 );
		Grocery item3 = new Grocery("Smith Natural White Coconut Oil - 1.00 l                     ",1100.00);
		Grocery item4 = new Grocery("Silvermill Pure Coconut Oil - 500.00 ml                      ",500.00 );
		Grocery item5 = new Grocery("Govi Aruna Turmeric Flavoured Virgin Coconut Oil - 250.00 ml ",510.00 );
		Grocery item6 = new Grocery("Kist Mango Barbecue Sauce - 400.00 g                         ",340.00 );
		Grocery item7 = new Grocery("Tabasco Pepper Sauce - 60 ml                                 ",525.00 );
		Grocery item8 = new Grocery("MD Chilli Sauce - 400.00 g                                   ",350.00 );
		Grocery item9 = new Grocery("Edinborough Oyster Sauce - 385.00 g                          ",360.00 );
		Grocery item10 = new Grocery("Pasta Roma Pasta Sauce Garlic - 350.00 g                    ",480.00 );
		
		GroceryList.put(1,item1);
		GroceryList.put(2,item2);
		GroceryList.put(3,item3);
		GroceryList.put(4,item4);
		GroceryList.put(5,item5);
		GroceryList.put(6,item6);
		GroceryList.put(7,item7);
		GroceryList.put(8,item8);
		GroceryList.put(9,item9);
		GroceryList.put(10,item10);
		
	}
	
		


}

