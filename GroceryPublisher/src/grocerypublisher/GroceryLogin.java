package grocerypublisher;

public class GroceryLogin {
	
	private String userName,password;
	
	public GroceryLogin(String userName,String password) {
		this.userName = userName;
	    this.password = password;
	    
	}

	public String getUsername() {
		return this.userName;
		
	}
	
	public String getPassword() {
		return this.password;
		
	}
	
	public boolean validate()
	{
		// Set with -Dgrocery.user=... and -Dgrocery.password=... in the run configuration.
		String expectedUser = System.getProperty("grocery.user");
		String expectedPassword = System.getProperty("grocery.password");
		
		if(expectedUser == null || expectedPassword == null)
		{
			System.out.println("Set grocery.user and grocery.password to sign in.");
			return false;
		}
		return expectedUser.equals(this.userName) && expectedPassword.equals(this.password);
		
	}
	
	
}
