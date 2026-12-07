
package SignIn;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLogin() {

        LoginPage loginPage = new LoginPage(driver, wait);

        // Enter the registered email address
        loginPage.enterEmail("moole.dev.2@gmail.com");

        // Click the Sign In button
        loginPage.clickSignIn();

        System.out.println("Login submission completed");
    }
}
