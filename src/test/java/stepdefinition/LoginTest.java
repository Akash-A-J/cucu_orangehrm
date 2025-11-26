package stepdefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginTest {
	
	WebDriver driver=Hooks.driver;
	@Given("I am on the orangehrm login page")
	public void i_am_on_the_orangehrm_login_page() {

		System.out.println("websit is loaded");
//		driver=new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(70));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

	@When("I enter username {string} and password {string}")
	public void type_in_username_and_the_password(String username, String password) {

		System.out.println("type in the uname and the password");
		WebElement uname=driver.findElement(By.xpath("//input[@name='username']"));
		uname.sendKeys(username);
		WebElement pass=driver.findElement(By.xpath("//input[@name='password']"));
		pass.sendKeys(password);
	}

	@And("I click login")
	public void click_the_login_button() {

		System.out.println("login");
		WebElement clk=driver.findElement(By.xpath("//button[@type='submit']"));
		clk.click();
	}

	@Then("I should land on the products page")
	public void go_to_the_home_page() {

		System.out.println("go to the home page");
	}
	@When("I enter the following users")
    public void enterUsers(DataTable table) {
        table.asMaps().forEach(row -> {
            driver.findElement(By.xpath("//input[@name='username']")).sendKeys(row.get("username"));
            driver.findElement(By.xpath("//input[@name='password']")).sendKeys(row.get("password"));
            driver.findElement(By.xpath("//button[@type='submit']")).click();
            System.out.println("Login attempted for: " + row.get("username"));
            driver.navigate().back(); // go back to login page for next data
        });
}
}
