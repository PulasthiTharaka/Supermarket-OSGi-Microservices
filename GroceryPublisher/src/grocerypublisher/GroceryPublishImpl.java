package grocerypublisher;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class GroceryPublishImpl implements GroceryPublish{
	
	public static int categoryType = 0;
	ArrayList <String> category = new ArrayList();

	@Override
	public void displayList() { //Display List Details
		category.clear();
		this.addList();
		System.out.println("\n      ****  Welcome to the Dillons Supermarket Grocery Section  **** \n            --------------------------------------------------- \n");
		System.out.println("Shop By Category");
		
		for (int i=0; i<category.size(); i++) {
			System.out.println(category.get(i));
		}
		
		Scanner sc = new Scanner(System.in);
		System.out.print("\nPlease Select the Grocery Category (make sure to enter the category no) :");
		
		try {
			categoryType = sc.nextInt();
		}catch(InputMismatchException e) {
			System.out.println("\n********* Please Make Sure to enter a vaild category number *********");
			this.displayList();
		}
		
		switch (categoryType) {
		case 1 : List category1 = new Pasta_and_Rice();
		category1.addList();
		category1.getList();
		category1.orderItems();
		          category1.calculatePrice();
		         break;
		case 2 : List category2 = new Snacks_and_Confectionery();
		category2.addList();
        category2.getList();
        category2.orderItems();
        category2.calculatePrice();
	        break;
        
		case 3 : List category3 = new Oils_and_Condiments();
        category3.addList();
        category3.getList();
        category3.orderItems();
        category3.calculatePrice();
break;

		case 4 : List category4 = new Spicies_and_Seeds();
        category4.addList();
        category4.getList();
        category4.orderItems();
        category4.calculatePrice();
break;
		case 5 : List category5 = new Fruits_and_Vegetables();
        category5.addList();
        category5.getList();
        category5.orderItems();
        category5.calculatePrice();
break;
		default:
			System.out.println("\n****** Please Make sure to enter a valid item number ******");
			this.displayList();
	}                  
		                  
		}
		
		

	@Override
	public void addList() {
		// Add menu items to the array list
		category.add("\nNo \t Type \n");
		category.add("1 \t Pasta and Rice");
		category.add("2 \t Snacks and Confectionery");
		category.add("3 \t Oils and Condiments");
		category.add("4 \t Spicies and Seeds");
		category.add("5 \t Vegetables and Fruits");

		
		
	}

}
