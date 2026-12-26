package bakerysubscriber;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;

import bakerypublisher.BakeryPublish;

import java.util.*;

public class BakerySubActivator implements BundleActivator {

	ServiceReference bakeryserviceReference;
	Scanner sc = new Scanner(System.in);
	String select = null;

	
	public void start(BundleContext bundleContext) throws Exception {
		System.out.println("\nWhat do you preffer ?\n\n If Grocery - G \n If Bakery - B \n If Fisheries - F \n If Pharmacy - P");
		System.out.println();
		System.out.print("Enter you selection here: ");
		select = sc.nextLine();
	
		if (select.equals("B") || select.equals("b")) {
			
			System.out.println("User selected Bakery section");
			System.out.println();
			bakeryserviceReference = bundleContext.getServiceReference(BakeryPublish.class.getName());
			BakeryPublish bakerypublish = (BakeryPublish) bundleContext.getService(bakeryserviceReference);
			System.out.println(bakerypublish.welcome());
			bakerypublish.provideBakeryService();
		}
	}

	public void stop(BundleContext bundleContext) throws Exception {
		System.out.println("Thank you for ordering foods!! Good Bye!!");
		bundleContext.ungetService(bakeryserviceReference);
	}

}
