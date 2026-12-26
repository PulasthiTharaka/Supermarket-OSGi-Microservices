package meatsandseafoodspublisher;

import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class MeatsAndSeafoodsActivator implements BundleActivator {

	ServiceRegistration publishServiceRegistration;
	
	public void start(BundleContext bundleContext) throws Exception {
		System.out.println("********* Dillons Supermarket ***********");
		MeatsAndSeafoodsPublish meatAndSeafoodsPublisher = new  MeatsAndSeafoodsPublishImpl();
		publishServiceRegistration = bundleContext.registerService(MeatsAndSeafoodsPublish.class.getName(), meatAndSeafoodsPublisher,null);
		
	}

	public void stop(BundleContext bundleContext) throws Exception {
		System.out.println("Thank you , Visit Us Again !!!");
		publishServiceRegistration.unregister();
	}

}
