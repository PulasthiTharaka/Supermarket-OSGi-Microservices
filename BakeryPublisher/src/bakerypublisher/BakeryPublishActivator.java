package bakerypublisher;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class BakeryPublishActivator implements BundleActivator {

	ServiceRegistration publishBakeryServiceRegistration;

	
	public void start(BundleContext context) throws Exception {
		System.out.println("Welcome to Bakery Section...");
		BakeryPublish bakeryPublisher = new BakeryPublishImpl();
		publishBakeryServiceRegistration = context.registerService(BakeryPublish.class.getName(), bakeryPublisher, null);
	}

	public void stop(BundleContext context) throws Exception {
		
		System.out.println("Thank you for ordering, Visit Us Again !! Have a Nice Day!!");
		publishBakeryServiceRegistration.unregister();
	}

}
