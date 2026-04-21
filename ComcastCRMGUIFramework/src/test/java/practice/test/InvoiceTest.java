package practice.test;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

//import com.comcast.crm.basetest.BaseClass;

//import junit.framework.Assert;
@Listeners(com.comcast.crm.listnerutility.ListImpClass.class)
public class InvoiceTest {
	
	@Test(retryAnalyzer=com.comcast.crm.listnerutility.RetryListenerImp.class)
	public void activeteSim() {
		System.out.println("execute  createInvoiceTest");
		
		//String actTitle=driver.getTitle();
		//Assert.assertEquals("", "Login");
		System.out.println("step-1");
		System.out.println("step-2");
		System.out.println("step-3");
		System.out.println("step-4");

		
		
	}
	

}
