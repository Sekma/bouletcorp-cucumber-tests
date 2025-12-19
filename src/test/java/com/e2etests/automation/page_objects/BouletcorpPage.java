package com.e2etests.automation.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import com.e2etests.automation.utils.ConfigFileReader;
import com.e2etests.automation.utils.Setup;

public class BouletcorpPage {
	private ConfigFileReader configFileReader; 
	
	final static String BUTTON_APROPOS = "//a[normalize-space()='à propos']";
	final static String TWITCH_WIDGET = "//img[@src='/buttons/twitch.png']";
	final static String OCTODON_WIDGET = "//img[@src='/buttons/masto.png']";
	final static String INSTA_WIDGET = "//img[@src='/buttons/insta.png']";
	
	/** @FindBy **/
	@FindBy(how = How.XPATH, using = BUTTON_APROPOS)
	public static WebElement buttonApropos;
	
	@FindBy(how = How.XPATH, using = TWITCH_WIDGET)
	public static WebElement twitchWidget;
	
	@FindBy(how = How.XPATH, using = OCTODON_WIDGET)
	public static WebElement octodonWidget;
	
	@FindBy(how = How.XPATH, using = INSTA_WIDGET)
	public static WebElement instaWidget;
		
	/** Create methods **/
	
	public BouletcorpPage() {
		PageFactory.initElements(Setup.getDriver(), this);
		this.configFileReader = new ConfigFileReader();
	}
	
	public void checkUrlChanged() {
		String actualUrl = Setup.getDriver().getCurrentUrl();
		System.out.println("Url of the page is : "+actualUrl);
		
		String url = configFileReader.getProperties("bouletcorp.url");
		
		if(actualUrl.equals(url)) {
			System.out.println("Failed : The url is not changed !");
		}else {
			System.out.println("Success : The url is changed .");
		}
	}
	public void clickOnAproposButton() {
		buttonApropos.click();
	}
	

}
