package aoutomation;

import java.sql.Driver;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MyTestCases extends MyData {
	WebDriver driver = new EdgeDriver();
	String myWebsite = "https://automationteststore.com/";
	String SginupPage = "https://automationteststore.com/index.php?rt=account/create";

	@BeforeTest
	public void meySetup() {
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get(myWebsite);
	}

	@Test(priority = 1)
	public void SginUpTest() throws InterruptedException {
		driver.navigate().to(SginupPage);
		WebElement ferstnameinput = driver.findElement(By.id("AccountFrm_firstname"));
		WebElement LastNameInput = driver.findElement(By.id("AccountFrm_lastname"));
		WebElement EmailInput = driver.findElement(By.id("AccountFrm_email"));
		WebElement theTelephone = driver.findElement(By.id("AccountFrm_telephone"));
		WebElement fax = driver.findElement(By.id("AccountFrm_fax"));
		WebElement COMPANY = driver.findElement(By.id("AccountFrm_company"));
		WebElement ZIPCode = driver.findElement(By.id("AccountFrm_postcode"));
		WebElement address = driver.findElement(By.id("AccountFrm_address_1"));
		WebElement TheCountry = driver.findElement(By.id("AccountFrm_country_id"));

		Select mySelectForCountry = new Select(TheCountry);
		mySelectForCountry.selectByVisibleText("Jordan");
		Thread.sleep(3000);

		WebElement TheState = driver.findElement(By.id("AccountFrm_zone_id"));
		Select mySelectForState = new Select(TheState);
		mySelectForState.selectByIndex(selectStaterandomindex);
		List<WebElement> AllTheState = TheState.findElements(By.tagName("option"));
		String City = AllTheState.get(selectStaterandomindex).getText();
		WebElement TheCity = driver.findElement(By.id("AccountFrm_city"));
		WebElement Theloginname = driver.findElement(By.id("AccountFrm_loginname"));
		WebElement Thepassword = driver.findElement(By.id("AccountFrm_password"));
		WebElement TheConfirmpassword = driver.findElement(By.id("AccountFrm_confirm"));

		WebElement chickbutton = driver.findElement(By.id("AccountFrm_agree"));
		WebElement Thecontinue = driver.findElement(By.cssSelector(".btn.btn-orange.pull-right.lock-on-click"));

		ferstnameinput.sendKeys(TheFirstName);
		Thread.sleep(3000);
		LastNameInput.sendKeys(TheLastNam);
		EmailInput.sendKeys(TheEmail);
		theTelephone.sendKeys(Telephone);
		fax.sendKeys(Fax);
		COMPANY.sendKeys(Company);
		address.sendKeys(Address);
		TheCity.sendKeys(City);
		ZIPCode.sendKeys(thezipcod);
		Theloginname.sendKeys(loginName);
		Thepassword.sendKeys(Password);
		TheConfirmpassword.sendKeys(Password);
		chickbutton.click();
		Thecontinue.click();
		String ACtualValueMessage = driver.findElement(By.className("maintext")).getText();
		Assert.assertEquals(ACtualValueMessage, ExpectedMessage);

	}

	@Test(priority = 2)
	public void logout() throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(By.linkText("Logoff")).click();
		boolean Actiuallogoutmessage = driver.getPageSource().contains(Expectedlogoutmessage);
		boolean ExpectedValue = true;
		Assert.assertEquals(Actiuallogoutmessage, ExpectedValue);
	}

	@Test(priority = 3)
	public void LoginPage() throws InterruptedException {

		driver.findElement(By.linkText("Login or register")).click();
		WebElement logininput = driver.findElement(By.id("loginFrm_loginname"));
		WebElement passinput = driver.findElement(By.id("loginFrm_password"));
		logininput.sendKeys(loginName);
		passinput.sendKeys(Password);
		WebElement loginButton = driver.findElement(By.xpath("//button[normalize-space()='Login']"));
		Thread.sleep(3000);
		loginButton.click();
		boolean ActualMessageForLogin = driver.getPageSource().contains(ExpectedMessageLOgin);
		Assert.assertEquals(ActualMessageForLogin, true);
	}

	@Test(priority = 4)
	public void addRandomItem() {
		driver.navigate().to(myWebsite);
		List<WebElement> AllItems = driver.findElements(By.className("prdocutname"));
		int RandomIndexForItem = rand.nextInt(AllItems.size());
		AllItems.get(9).click();
		
		
		//logic one
		//if(driver.getCurrentUrl().contains("product_id=116")) {
			//WebElement AvailableOption= driver.findElement(By.id("option344747"));
			//AvailableOption.click();
			//}
		//logic 2
		if(driver.getPageSource().contains("Out of Stock")) {
		driver.	navigate().back();
		List<WebElement> AlternativeItems = driver.findElements(By.className("prdocutname"));
		int AlternativeItem=rand.nextInt(AlternativeItems.size());
		AlternativeItems.get(AlternativeItem).click();
			
		}
		if(driver.getPageSource().contains("Out of Stock")||driver.getCurrentUrl().contains("product_id=116")) {
			driver.	navigate().back();
			List<WebElement> AlternativeItems = driver.findElements(By.className("prdocutname"));
			int AlternativeItem=rand.nextInt(AlternativeItems.size());
			AlternativeItems.get(AlternativeItem).click();
				
			}
		while(driver.getPageSource().contains("Out of Stock")||driver.getCurrentUrl().contains("product_id=116")) {
			driver.	navigate().back();
			List<WebElement> AlternativeItems = driver.findElements(By.className("prdocutname"));
			int AlternativeItem=rand.nextInt(AlternativeItems.size());
			AlternativeItems.get(AlternativeItem).click();}
		WebElement AddTOcart=driver.findElement(By.cssSelector(".cart"));
		AddTOcart.click();
	}
}
