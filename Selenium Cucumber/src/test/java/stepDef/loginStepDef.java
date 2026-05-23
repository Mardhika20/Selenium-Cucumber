package stepDef;

import io.cucumber.java.After;
import io.cucumber.java.Before;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.junit.Assert;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.loginPage;
import pages.resultPage;

public class loginStepDef {

    static WebDriver driver;

    loginPage login;

    @Before
    public void setup() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();
    }

    @After
    public void tearDown() {

        driver.quit();
    }

    @Given("User is on login page")
    public void userIsOnLoginPage() {

        driver.get("https://www.saucedemo.com/");
    }

    @When("User input username {string}")
    public void userInputUsername(String username) {

        login = new loginPage(driver);

        login.inputUsername(username);
    }

    @And("User input password {string}")
    public void userInputPassword(String password) {

        login.inputPassword(password);
    }

    @And("User click login button")
    public void userClickLoginButton() {

        login.clickLoginButton();
    }

    @Then("User redirected to inventory page")
    public void userRedirectedToInventoryPage() {

        resultPage result = new resultPage(driver);

        Assert.assertEquals(
                "https://www.saucedemo.com/inventory.html",
                result.getCurrentUrl()
        );
    }
}

//package stepDef;
//
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//
//import org.junit.Assert;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import pages.loginPage;
//import pages.resultPage;
//
//public class loginStepDef {
//
//    static WebDriver driver;
//
//    loginPage login;
//
//    // Hooks Before
//    @Before
//    public void setup() {
//
//        WebDriverManager.chromedriver().setup();
//
//        driver = new ChromeDriver();
//
//        driver.manage().window().maximize();
//    }
//
//    // Hooks After
//    @After
//    public void tearDown() {
//
//        // driver.quit();
//    }
//
//    @Given("User is on login page")
//    public void userIsOnLoginPage() {
//
//        driver.get("https://www.saucedemo.com/");
//    }
//
//    @When("User input username {string}")
//    public void userInputUsername(String username) {
//
//        login = new loginPage(driver);
//
//        login.inputUsername(username);
//    }
//
//    @And("User input password {string}")
//    public void userInputPassword(String password) {
//
//        login.inputPassword(password);
//    }
//
//    @And("User click login button")
//    public void userClickLoginButton() {
//
//        login.clickLoginButton();
//    }
//
//    @Then("User redirected to inventory page")
//    public void userRedirectedToInventoryPage() {
//
//        resultPage result = new resultPage(driver);
//
//        Assert.assertEquals(
//                "https://www.saucedemo.com/inventory.html",
//                result.getCurrentUrl()
//        );
//    }
//
//    @Then("User failed login")
//    public void userFailedLogin() {
//
//        resultPage result = new resultPage(driver);
//
//        Assert.assertTrue(
//                result.errorDisplayed()
//        );
//    }
//}