package stepDefination;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class LoginPractice {
	WebDriver driver;
	@Given("^user launch (.*) the application$")
	public void user_launch_https_practice_expandtesting_com_login_the_application(String url) {
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
	   WebElement loginpage = driver.findElement(By.xpath("//li[text()='Login Page']"));
	 String login = loginpage.getText();
	  Assert.assertEquals(login, "Login Page");
	}

	@When("^user enters (.*) and (.*)$")
	public void user_enters_username_and_password(String username, String password) {
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("password")).sendKeys(password);
		
	    
	}

	@When("clicks the login button")
	public void clicks_the_login_button() throws InterruptedException {
		WebElement loginButton = driver.findElement(By.id("submit-login"));
		Thread.sleep(2000);
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView()",loginButton );
		Thread.sleep(2000);
	    loginButton.click();
	}

	@Then("user should be navigated to the home page")
	public void user_should_be_navigated_to_the_home_page() {
	    @Nullable
		String securePage = driver.getTitle();
	    Assert.assertEquals(securePage, "Secure Page page for Automation Testing Practice");
	    driver.quit();
	}

	
}
