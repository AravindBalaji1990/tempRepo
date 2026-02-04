package stepdefinitionpack;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.remote.AutomationName;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class SwaglabLoginPage {
    public static AndroidDriver driver;

    @Given("User will be able to open the app in andorid")
    public void user_will_be_able_to_openthe_app_in_andorid() throws InterruptedException, MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName("29221JEGR00379");
        options.setAutomationName(AutomationName.ANDROID_UIAUTOMATOR2);
        options.setAppPackage("com.swaglabsmobileapp");
        options.setAppActivity("com.swaglabsmobileapp.MainActivity");
        options.setAppWaitForLaunch(true);
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        Thread.sleep(3000);

    }

    @When("the user enter the username")
    public void the_user_enter_the_username() {

        driver.findElement(AppiumBy.xpath("//android.widget.EditText[@content-desc='test-Username']")).sendKeys("standard_user");

    }

    @When("the user enter the password")
    public void the_user_enter_the_password() {
        driver.findElement(AppiumBy.xpath("//android.widget.EditText[@content-desc='test-Password']")).sendKeys("secret_sauce");


    }

    @Then("the user clicks the login")
    public void the_user_clicks_the_login() {
        driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text=\"LOGIN\"]")).click();

    }

    @Then("the user is able to view the dashbaord")
    public void the_user_is_able_to_view_the_dashbaord() {
        new WebDriverWait(driver, Duration.ofSeconds(60)).until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text=\"PRODUCTS\"]")));
        Assert.assertTrue(driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text=\"PRODUCTS\"]")).isDisplayed());
    }
}
