package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	public WebDriver driver;							
	public HomePage(WebDriver driver)			 

	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(linkText="Organizations")
	private WebElement orgLink;
	
	@FindBy(linkText="Contact")
	private WebElement contactLink;
	
	@FindBy(linkText="Campaigns")
	private WebElement campaignlink;
	
	@FindBy(linkText="More")
	private WebElement morelink;
	
	public WebElement getorgLink()
	{
		return orgLink;
		
	}
	
	public WebElement getcontactLink()
	{
		return contactLink;
	
	}
	
	public void navigateToCampaignPage()
	{
		Actions act=new Actions(driver);
		act.moveToElement(morelink).perform();
	}
	public void logout() 
	{
		//driver.close();
	}

	
}


