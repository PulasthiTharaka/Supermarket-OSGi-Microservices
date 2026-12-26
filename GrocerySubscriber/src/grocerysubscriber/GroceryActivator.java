package grocerysubscriber;

import grocerypublisher.GroceryLogin;
import grocerypublisher.GroceryPublish;


import java.util.Scanner;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;

public class GroceryActivator implements BundleActivator {


	ServiceReference serviceReference;
	Scanner sc = new Scanner(System.in);
	String select = null;

	public void start(BundleContext bundleContext) throws Exception {
		
		
		
		System.out.print("\n               Welcome to the Management Panel      \n               ________________________________\n\n         1. Grocery Management            -    G \n         2. Bakery Management             -    B \n         3. Seafood Store Management      -    F \n         4. Pharmacy Management           -    P");
		System.out.print("\n\nEnter the Category Type here :");
		select = sc.next();
		
		if(select.equals("G") || select.equals("g")) {
			
			System.out.println();
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter the User Name : ");
			String name = sc.nextLine();
			
			System.out.print("Enter the Password : ");
			String pwd = sc.nextLine();
			
			GroceryLogin obj = new GroceryLogin(name,pwd);
			if (obj.validate())
			{
				System.out.println();
				serviceReference = bundleContext.getServiceReference(GroceryPublish.class.getName());
				GroceryPublish groceryPublisher =  (GroceryPublish) bundleContext.getService(serviceReference);
				groceryPublisher.displayList();
			}
			
			//System.out.println();
			//serviceReference = bundleContext.getServiceReference(GroceryPublish.class.getName());
			//GroceryPublish groceryPublisher =  (GroceryPublish) bundleContext.getService(serviceReference);
			//groceryPublisher.displayList();
			
			
		}
	}

	public void stop(BundleContext bundleContext) throws Exception {
		System.out.println("Thanks for your great Service ..good bye!!");
		bundleContext.ungetService(serviceReference);
	}

}
