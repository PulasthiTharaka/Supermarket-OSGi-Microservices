package pharmacypublisher;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class PharmacyActivator implements BundleActivator {

	ServiceRegistration publishServiceRegistration;

	public void start(BundleContext bundleContext) throws Exception {
		System.out.println("********* Dillons Supermarket ***********");
		PharmacyPublish pharmacyPublisher = new PharmacyPublisherImpl();
		publishServiceRegistration = bundleContext.registerService(PharmacyPublish.class.getName(),pharmacyPublisher,null);
		
	}

	public void stop(BundleContext bundleContext) throws Exception {
		System.out.println("Thank you , Visit Us Again !!!");
		publishServiceRegistration.unregister();
	}

}
