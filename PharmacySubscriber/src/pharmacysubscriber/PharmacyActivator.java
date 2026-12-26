package pharmacysubscriber;

import java.util.Scanner;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceReference;
import pharmacypublisher.PharmacyPublish;

public class PharmacyActivator implements BundleActivator {

	ServiceReference serviceReference;
	Scanner sc = new Scanner(System.in);
	String select = null;
	
	public void start(BundleContext bundleContext) throws Exception {
		System.out.print("\nWhat do you preffer ?\n\n If Add Items - A \n If Remove Items - B \n If Genarate Bill - G\n");
		System.out.print("\n\nEnter the Category code here : ");
		select = sc.next();
		
		if(select.equals("G") || select.equals("G")) {
			System.out.println();
			serviceReference = bundleContext.getServiceReference(PharmacyPublish.class.getName());
			PharmacyPublish pharmacyPublisher =  (PharmacyPublish) bundleContext.getService(serviceReference);
			pharmacyPublisher.displayMedicine();
		}
		
		if(select.equals("A") || select.equals("a")) {
			System.out.println();
			System.out.println("1\t Tablet");
			System.out.println("1\t Syrups");
			System.out.println("1\t Personal Care");
			System.out.println("1\t First Aid");
			System.out.println("1\t Health Devices");
			
			System.out.print("Enter the medice category that you want to add :");
			Scanner scanner= new Scanner(System.in);
			String type = null;
			type= scanner.next();
			
			if(type.equals("1")) {
				Scanner sc = new Scanner(System.in);
		        String[] array = new String[1];
		        int i=0;
		        int K=0;

		        do {
		K=0;
		            System.out.print("Enter Tablet Name : ");
		            array[i] = sc.nextLine();
		i++;
		            System.out.print("Do you want to add more? (Press 1 to continue or 0 to exit)  : ");
		            K= sc.nextInt();

		        }while(K==1);

		        for(int j=0; j<array.length; j++) {
		            System.out.println(array[j]);
		        }
			}
		    
		}
	}

	public void stop(BundleContext bundleContext) throws Exception {
		System.out.println("Thanks for your great Service ..good bye!!");
		bundleContext.ungetService(serviceReference);
	}

}
