package tests;

import base.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.TestData;

public class PlaygroundTests extends BaseTest {

    @Test
    public void simpleFormDemoTest() {

        driver.get("https://www.testmuai.com/selenium-playground/");
        driver.findElement(By.linkText("Simple Form Demo")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("simple-form-demo"));

        WebElement messageBox = driver.findElement(By.id("user-message"));
        messageBox.sendKeys(TestData.MESSAGE);

        driver.findElement(By.xpath("//button[text()='Get Checked Value']")).click();

        String displayedMsg = driver.findElement(By.cssSelector("#message")).getText();
        Assert.assertEquals(displayedMsg, TestData.MESSAGE);
    }

    @Test
    public void dragAndDropSliderTest() {

        driver.get("https://www.testmuai.com/selenium-playground/");
        driver.findElement(By.partialLinkText("Drag & Drop")).click();

        WebElement slider = driver.findElement(By.xpath("//input[@value='15']"));
        Actions actions = new Actions(driver);
        actions.dragAndDropBy(slider, 215, 0).perform();

        String value = slider.getAttribute("value");
        Assert.assertEquals(value, "95");
    }

    @Test
    public void inputFormSubmitTest() {

        driver.get("https://www.testmuai.com/selenium-playground/");
        driver.findElement(By.linkText("Input Form Submit")).click();

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebElement nameField = driver.findElement(By.name("name"));
        String validationMessage = nameField.getAttribute("validationMessage");
        Assert.assertTrue(validationMessage.contains("Please fill"));

        nameField.sendKeys("Kamna");
        driver.findElement(By.id("inputEmail4")).sendKeys("test@gmail.com");
        driver.findElement(By.name("password")).sendKeys("Test@123");
        driver.findElement(By.name("company")).sendKeys("Test Company");
        driver.findElement(By.name("website")).sendKeys("testmuai.com");

        Select country = new Select(driver.findElement(By.name("country")));
        country.selectByVisibleText("United States");

        driver.findElement(By.name("city")).sendKeys("New York");
        driver.findElement(By.name("address_line1")).sendKeys("Street 1");
        driver.findElement(By.name("address_line2")).sendKeys("Near Park");
        driver.findElement(By.name("state")).sendKeys("NY");
        driver.findElement(By.name("zip")).sendKeys("10001");

        driver.findElement(By.xpath("//button[text()='Submit']")).click();

        String successMsg = driver.findElement(By.cssSelector(".success-msg")).getText();
        Assert.assertEquals(successMsg, "Thanks for contacting us, we will get back to you shortly.");
    }
}