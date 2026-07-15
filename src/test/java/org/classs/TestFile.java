package org.classs;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TestFile {
	public class TestRunner {
		WebDriver Driver;

		@Given("user is on adaction login page")
		public void userIsOnAdactionLoginPage() {
			Driver = new ChromeDriver();
			Driver.get("https://adactinhotelapp.com/");
			Driver.manage().window().maximize();
		}

		@When("user enter valid username and password")
		public void userEnterValidUsernameAndPassword() {
			WebElement element = Driver.findElement(By.id("username"));
			element.sendKeys("kathir_0017");
			WebElement element2 = Driver.findElement(By.id("password"));
			element2.sendKeys("21BSit213");
		}

		@When("click on logic button")
		public void clickOnLogicButton() {
			WebElement click = Driver.findElement(By.name("login"));
			click.click();

		}

		@Then("user successfully logged in")
		public void userSuccessfullyLoggedIn() {

		}

		@Then("user redirects to search hotel page")
		public void userRedirectsToSearchHotelPage() {
			boolean contains = Driver.getTitle().contains("search hotel");
			Assert.assertTrue("verify", contains);
		}

	}

//,snippets = SnippetType.CAMELCASE, glue = "org.demo"
WebDriver driver;
@Given("user is on adaction login page")
public void userIsOnAdactionLoginPage() {
 driver = new ChromeDriver();
 driver.get("https://adactinhotelapp.com/");
 driver.manage().window().maximize();
}
@When("user enter vaild username and password")
public void userEnterVaildUsernameAndPassword() {
WebElement uname = driver.findElement(By.id("username"));
uname.sendKeys("kathir0017");
WebElement pass = driver.findElement(By.id("password"));
pass.sendKeys("21BSit213");
}
@When("click on login button")
public void clickOnLoginButton() {
	WebElement login = driver.findElement(By.name("login"));
	login.click();
	

}
@Then("user successfully logged in")
public void userSuccessfullyLoggedIn() {

}
@Then("user redirects to search hotel page")
public void userRedirectsToSearchHotelPage() {
 boolean value = driver.getTitle().contains("Search Hotel");
 Assert.assertTrue("verify", value); 
}

}