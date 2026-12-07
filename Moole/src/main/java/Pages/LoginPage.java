
package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.FluentWait;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Login page locators
    private By emailInput =
        By.xpath("//input[@type='email']");

    private By signInButton =
        By.xpath("//button[@data-tour='signup-submit' and @type='submit']");

    // Wait for 3 seconds to make browser actions visible
    private void waitAfterAction() {

        long startTime = System.nanoTime();

        new FluentWait<>(driver)
            .withTimeout(Duration.ofSeconds(4))
            .pollingEvery(Duration.ofMillis(100))
            .until(d -> System.nanoTime() - startTime >=
                Duration.ofSeconds(3).toNanos());
    }

    // Enter the registered email address
    public void enterEmail(String email) {

        WebElement emailField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(emailInput)
        );

        emailField.sendKeys(email);

        System.out.println("Email address entered successfully");

        waitAfterAction();
    }

    // Click the Sign In button
    public void clickSignIn() {

        WebElement signIn = wait.until(
            ExpectedConditions.elementToBeClickable(signInButton)
        );

        signIn.click();

        System.out.println("Sign In button clicked successfully");

        waitAfterAction();
    }

	public void login(String string) {
		// TODO Auto-generated method stub
		
	}
}
