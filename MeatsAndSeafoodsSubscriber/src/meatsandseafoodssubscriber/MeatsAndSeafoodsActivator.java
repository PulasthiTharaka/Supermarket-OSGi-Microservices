package meatsandseafoodssubscriber;


import java.util.Scanner;
import meatsandseafoodspublisher.MeatsAndSeafoodsPublish;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;


public class MeatsAndSeafoodsActivator implements BundleActivator {

	ServiceReference serviceReference;
	Scanner sc = new Scanner(System.in);
	String select = null;

	public void start(BundleContext bundleContext) throws Exception {
		System.out.print("\nEnter F to open the Meats and Seafoods section : ");
		select = sc.next();
		
		if(select.equals("F") || select.equals("f")) {
			//System.out.println("I want Meals , What are your available Meals that you have?");
			System.out.println();
			serviceReference = bundleContext.getServiceReference( MeatsAndSeafoodsPublish.class.getName());
			 MeatsAndSeafoodsPublish meatAndSeafoodsPublisher =  ( MeatsAndSeafoodsPublish) bundleContext.getService(serviceReference);
			meatAndSeafoodsPublisher.displayList();
			
			System.out.println("Press 1 to navigate back to the Main Menu or Press 0 to exit .....");
			String no = null;
			Scanner scannerObj = new Scanner(System.in);
			no = scannerObj.next();
			    
			if(no.equals("0")) 
			{
				System.exit(0);
			}
			else if(no.equals("1")) {
				System.out.print("\n               Welcome to the Management Panel      \n               ________________________________\n\n         1. Grocery Management            -    G \n         2. Bakery Management             -    B \n         3. Seafood Store Management      -    F \n         4. Pharmacy Management           -    P");
				System.out.print("\n\nEnter the Category Type here :");
				select = sc.next();
				
				if(select.equals("G") || select.equals("g")) {
					//System.out.println("I want Meals , What are your available Meals that you have?");
					System.out.println();
					serviceReference = bundleContext.getServiceReference(MeatsAndSeafoodsPublish.class.getName());
					MeatsAndSeafoodsPublish meatsAndSeafoodsPublisher =  (MeatsAndSeafoodsPublish) bundleContext.getService(serviceReference);
					meatsAndSeafoodsPublisher.displayList();
					
				}
		}
		}
	}

	public void stop(BundleContext bundleContext) throws Exception {
		System.out.println("Thanks for your great Service ..good bye!!");
		bundleContext.ungetService(serviceReference);
	}

}
