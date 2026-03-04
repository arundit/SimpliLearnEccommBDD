package stepDefinitions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class TestSteps {
	WebDriver driver;
	@Given("the user is on the home page")
	public void the_user_is_on_the_home_page() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://localhost/ecomm/index.html");
	   
	}

	@When("the user is able to click on the add to cart button")
	public void the_user_is_able_to_click_on_the_add_to_cart_button() {
	    driver.findElement(By.xpath("//a[@id='essenceCartBtn']")).click();
	}

	@When("the user is able to click on the checkout button")
	public void the_user_is_able_to_click_on_the_checkout_button() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement chkBtn=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[.='check out']")));
		chkBtn.click();
	}

	@When("the user is able to add all the required field in the billing address page")
	public void the_user_is_able_to_add_all_the_required_field_in_the_billing_address_page() throws InterruptedException  {
		
		driver.findElement(By.xpath("//input[@id='first_name']")).sendKeys("Arun");
		driver.findElement(By.xpath("//input[@id='last_name']")).sendKeys("Dit");
		driver.findElement(By.xpath("//input[@id='company']")).sendKeys("gewan");
		WebElement country=driver.findElement(By.xpath("//div[@class='nice-select w-100']"));
		country.click();
		//Thread.sleep(3000);
		String countryName="India";
		By optionsLocator = By.xpath("//div[contains(@class,'nice-select w-100')]//li");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator));
		List<WebElement> options = driver.findElements(optionsLocator);

		for (WebElement option : options) {
		    if (option.getText().equalsIgnoreCase(countryName)) {
		        option.click();
		        break;
		    }
		}
		WebElement address=driver.findElement(By.xpath("//input[@id='street_address']"));
	    address.sendKeys("ditindia kollam kerala");
	    WebElement postalCode=driver.findElement(By.xpath("//input[@id='postcode']"));
	    postalCode.sendKeys("694125");
	    WebElement city=driver.findElement(By.xpath("//input[@id='city']"));
	    city.sendKeys("Kollam");
	    driver.findElement(By.xpath("//input[@id='state']")).sendKeys("kerala");
	    driver.findElement(By.xpath("//input[@id='phone_number']")).sendKeys("701244");
	    driver.findElement(By.xpath("//input[@id='email_address']")).sendKeys("arun@gmail.com");
	   
	}

	@When("the user is able to click on the place order button")
	public void the_user_is_able_to_click_on_the_place_order_button() {
		driver.findElement(By.xpath("//a[.='Place Order']")).click();
	    
	}




}
