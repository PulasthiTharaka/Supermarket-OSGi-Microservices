package bakerypublisher;

import java.util.*;
import java.util.Map.Entry;

public class BakeryPublishImpl implements BakeryPublish{

	Map<String, Double> bakeryItemList = new HashMap<>();
	ArrayList<BakeryItem> bakeryItemsList = new ArrayList<BakeryItem>();
	
	Map<Integer, BakeryItem> bakeryItemNumberList = new HashMap<>();
	
	ArrayList<BakeryOrderList> orderList = new ArrayList<BakeryOrderList>();
	ArrayList<Integer> orderedList = new ArrayList<Integer>();
	
	double totalPrice = 0.0;
	
	@Override
	//welcome message
	public String welcome() {
		// TODO Auto-generated method stub
		return "Welcome to our bakery section service";
	}

	@Override
	public void addBakeryItem() {
		// TODO Auto-generated method stub
		
//		bakeryItemList.put("Bread	/t", 100.00);
//		bakeryItemList.put("Egg Roll	/t", 70.00);
//		bakeryItemList.put("Fish Roll	/t", 80.00);
//		bakeryItemList.put("Vegetable Roll	/t", 80.00);
//		bakeryItemList.put("Tea Bun	/t", 60.00);
		
		BakeryItem bakeryitem1 = new BakeryItem("	Bread			", 100.00);
		bakeryItemsList.add(bakeryitem1);
		BakeryItem bakeryitem2 = new BakeryItem("	Egg Roll		", 70.00);
		bakeryItemsList.add(bakeryitem2);
		BakeryItem bakeryitem3 = new BakeryItem("	Fish Roll		", 80.00);
		bakeryItemsList.add(bakeryitem3);
		BakeryItem bakeryitem4 = new BakeryItem("	Vegetable Roll		", 80.00);
		bakeryItemsList.add(bakeryitem4);
		BakeryItem bakeryitem5 = new BakeryItem("	Tea Bun			", 60.00);
		bakeryItemsList.add(bakeryitem5);
		BakeryItem bakeryitem6 = new BakeryItem("	Chocolate Donut		", 80.00);
		bakeryItemsList.add(bakeryitem6);
		BakeryItem bakeryitem7 = new BakeryItem("	Vanila Donut		", 70.00);
		bakeryItemsList.add(bakeryitem7);
		BakeryItem bakeryitem8 = new BakeryItem("	Chicken puff		", 90.00);
		bakeryItemsList.add(bakeryitem8);
		BakeryItem bakeryitem9 = new BakeryItem("	Hot Dog			", 90.00);
		bakeryItemsList.add(bakeryitem9);
		BakeryItem bakeryitem10 = new BakeryItem("	Burger			", 100.00);
		bakeryItemsList.add(bakeryitem10);
		
		
	}

	@Override
	public void addItemNumber() {
		// TODO Auto-generated method stub
		int bakeryItemNumber = 1;
		
		for(BakeryItem bakeryitem : bakeryItemsList) {
			bakeryItemNumberList.put(bakeryItemNumber, bakeryitem);
			bakeryItemNumber++;
		}
	}

	@Override
	public void displayBakeryMenu() {
		// TODO Auto-generated method stub
		
		Set<Map.Entry<Integer, BakeryItem>> foods = bakeryItemNumberList.entrySet();
		String heading1 = "Number";
		String heading2 = "Item";
		String heading3 = "Price";
		
		System.out.println();
		System.out.println("*****Bakery Menu List*****");
		System.out.println();
		
//		System.out.println("");
		//display bakery menu
		System.out.format("%3.3s %8.20s %26.6s", heading1, heading2, heading3 + "\n");
	
		for(Entry<Integer, BakeryItem> item : foods) {
			
			BakeryItem item2 = item.getValue();
			
			System.out.format("%3.3s %10.20s %3.6s", item.getKey(), 
			item2.getName(),item2.getPrice(), "LKR" + "\n");
			
			System.out.println();
		}
		
		System.out.println();
	}

	//Ordering process
	public void orderBakeryItems() {
		
		boolean more = true;
		Scanner sc = new Scanner (System.in);
		
		System.out.print("Please Enter Item Number for order : ");
		Integer indexNumber = 0;
		indexNumber = sc.nextInt();
		orderedList.add(indexNumber);
		
		System.out.print("Enter quantity : ");
		int quantity;
		quantity = sc.nextInt();
		BakeryOrderList order = new BakeryOrderList(indexNumber, quantity);
		orderList.add(order);
		
		System.out.print("Do you want add another item for the order? (Yes/No) : ");
		String response = "Yes";
		response = sc.next();
		System.out.println();
		
		if (response.equals("No") || response.equals("no")) {
			more = false;
		}
		
		while (more) {
			System.out.print("Please Enter Item Number for order : ");
			
			indexNumber = sc.nextInt();
			orderedList.add(indexNumber);
			
			System.out.print("Enter quantity : ");
			
			quantity = sc.nextInt();
			BakeryOrderList order1 = new BakeryOrderList(indexNumber, quantity);
			orderList.add(order1);
			
			System.out.print("Do you want add another item for the order? (Yes/No) : ");
			
			response = sc.next();
			System.out.println();
			
			if (response.equals("No") || response.equals("no")) {
				more = false;
			}
			
//			if ((!response.equals("Yes")) ||(!response.equals("yes")) && (!response.equals("No")) || (!response.equals("no"))) {
			if (!response.equals("Yes") && !response.equals("No")) {
				System.out.println("Please enter a valid response (Yes/No) : ");
				System.out.print("Do you want add another item for the order? (Yes/No) : ");
				response = sc.next();
				

				if (response.equals("No") || response.equals("no")) {
					more = false;
				}
			
			}
			
		}
	}
	
	
	//calculate the bill
	public void calculateBakeryBill() {
		for(BakeryOrderList order : orderList) {
			
			if(bakeryItemNumberList.containsKey(order.getOrderNumber())) {
				BakeryItem orderedBakeryItem = bakeryItemNumberList.get(order.getOrderNumber());
				double price = orderedBakeryItem.getPrice()*order.getQuantity();
			
				totalPrice = totalPrice + price;
			}
		}
	}
	
	public void displayBakeryBill() {
	
	int index = 1;
	
	System.out.println();
	System.out.println("\t-------------------------------------\t\t\t");
	System.out.println("\t\t**** Bakery Bill **** \n\t\t\t");
	
		for(BakeryOrderList order : orderList) {
			if (bakeryItemNumberList.containsKey(order.getOrderNumber())) {
			
			BakeryItem orderedItem = bakeryItemNumberList.get(order.getOrderNumber());
		
			System.out.println(index + " " + orderedItem.getName() + "x"
					+ order.getQuantity() + "= " + order.getQuantity() * orderedItem.getPrice());
		 
			index++;
			}
		}
		
		System.out.println("\nTotal = " + totalPrice + "LKR");
		System.out.println();
		System.out.println("\t-------------------------------------\t\t\t");
	}
	
	
	
	@Override
	public void provideBakeryService() {
		// TODO Auto-generated method stub
		
		this.addBakeryItem();
		this.addItemNumber();
		this.displayBakeryMenu();
		
		try {
			this.orderBakeryItems();
		}catch(InputMismatchException e) {
			System.out.println("\n ** Please Make sure to enter a vaid number!! **");
			this.orderBakeryItems();
		}
		
		
		this.calculateBakeryBill();
		this.displayBakeryBill();
	}

	

	
}
