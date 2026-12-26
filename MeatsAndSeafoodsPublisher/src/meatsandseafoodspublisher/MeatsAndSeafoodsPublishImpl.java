package meatsandseafoodspublisher;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import meatsandseafoodspublisher.Chicken;
import meatsandseafoodspublisher.MeatsAndSeafoodsList;
import meatsandseafoodspublisher.Fish;
import meatsandseafoodspublisher.Pork;
import meatsandseafoodspublisher.Beef;
import meatsandseafoodspublisher.Mutton;

public class MeatsAndSeafoodsPublishImpl implements MeatsAndSeafoodsPublish{

	public static int categoryType = 0;
	ArrayList <String> category = new ArrayList();
	
	@Override
	public void displayList() {
		
		category.clear();
		this.addList();
		System.out.println("\nWelcome to the Dillons Supermarket Meat and Seafood  Section\n");
		System.out.println("Shop By Category");
		
		for (int i=0; i<category.size(); i++) {
			System.out.println(category.get(i));
		}
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("\nPlease Select the Meat and Seafood Category (make sure to enter the category no) :");
		
		try {
			categoryType = scanner.nextInt();
		}catch(InputMismatchException e) {
			System.out.println("\n********* Please Make Sure to enter a vaild category number *********");
			this.displayList();
		}
		
		switch (categoryType) {
		case 1 : MeatsAndSeafoodsList category1 = new Chicken();
		category1.addList();
		category1.getList();
		category1.orderItems();
		          category1.calculatePrice();
		         break;
		case 2 : MeatsAndSeafoodsList category2 = new Pork();
		category2.addList();
        category2.getList();
        category2.orderItems();
        category2.calculatePrice();
	        break;
        
		case 3 : MeatsAndSeafoodsList category3 = new Mutton();
        category3.addList();
        category3.getList();
        category3.orderItems();
        category3.calculatePrice();
break;

		case 4 : MeatsAndSeafoodsList category4 = new Fish();
        category4.addList();
        category4.getList();
        category4.orderItems();
        category4.calculatePrice();
break;
		case 5 : MeatsAndSeafoodsList category5 = new Beef();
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
		category.add("\nNo \t Type \n");
		category.add("1 \t Chicken");
		category.add("2 \t Pork");
		category.add("3 \t Mutton");
		category.add("4 \t Fish");
		category.add("5 \t Beef");
		
	}

}
