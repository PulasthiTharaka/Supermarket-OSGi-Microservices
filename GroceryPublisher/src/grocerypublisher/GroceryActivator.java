package grocerypublisher;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class GroceryActivator implements BundleActivator {

	ServiceRegistration publishServiceRegistration;

	public void start(BundleContext bundleContext) throws Exception {
		System.out.println("          ********* Dillons Supermarket ***********");
		GroceryPublish groceryPublisher = new GroceryPublishImpl();
		publishServiceRegistration = bundleContext.registerService(GroceryPublish.class.getName(),groceryPublisher,null);
		
	}

	public void stop(BundleContext bundleContext) throws Exception {
		System.out.println("Thank you , Visit Us Again !!!");
		publishServiceRegistration.unregister();
	}

}
