package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utilities.DataSet;
import utilities.DriverSetup;

import java.time.Duration;

public class TestLoginPage extends DriverSetup {
    HomePage homePage = new HomePage();
    LoginPage loginPage = new LoginPage();

    @BeforeMethod(alwaysRun = true)
    @Test(priority = 0, description = " visit site & checking title")
    public void setup_class() {
        homePage.loadHomePage();
        homePage.clickOnElement(homePage.login_signup_btn);
    }

    @Test(priority = 0, description = " User log in with valid Credentials")
    public void testLoginWithValidCredentials() {
        loginPage.writeOnElement(loginPage.email_input_box, loginPage.username);
        loginPage.writeOnElement(loginPage.password_input_box, loginPage.password);
        loginPage.clickOnElement(loginPage.login_btn);
        Assert.assertTrue(homePage.isVisible(homePage.logout_btn));
//        Assert.assertFalse(loginPage.isVisible(loginPage.login_btn));
    }

    @Test(priority = 1, description = "checkout book")
    public void selectLekhokfromMenu() throws InterruptedException {
        testLoginWithValidCredentials();
        loginPage.clickOnElement(loginPage.lekhok_Btn);
        loginPage.scrollByAmount(0, 1000);
        loginPage.clickOnElement(loginPage.nextPage_btn);
        loginPage.clickOnElement(loginPage.selectAuthor_btn);
        loginPage.clickOnElement(loginPage.bookDetails_btn);
        loginPage.clickOnElement(loginPage.order_btn);
        // Wait for modal to appear
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));

        // Wait until modal becomes visible
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(
                loginPage.modalAppear
        ));
        // Click on "অর্ডার সম্পন্ন করুন" (Complete order)
        WebElement completeBtn = wait.until(ExpectedConditions.elementToBeClickable(loginPage.orderComplete_btn));
        completeBtn.click();

        // You can then verify navigation or modal disappearance
        wait.until(ExpectedConditions.invisibilityOf(modal));
        loginPage.clearAndWriteOnElement(loginPage.edited_name_field, loginPage.edit_name);
        loginPage.selectFromDropdown(loginPage.district_path, loginPage.district);
        try {
            Thread.sleep(2000); // 2 seconds, adjust as needed
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        loginPage.selectFromDropdown(loginPage.subDistrict_path, loginPage.subdistrict);
        loginPage.writeOnElement(loginPage.address, loginPage.full_address);
        loginPage.writeOnElement(loginPage.other_info, loginPage.oder_comments);
        Thread.sleep(2000);
        loginPage.checkBoxClick(loginPage.ship_to_office);
        loginPage.checkBoxClick(loginPage.gift_paper);
//        loginPage.checkBoxClick(loginPage.ship_to_different_address);
        Thread.sleep(2000);

        WebDriverWait waitTime = new WebDriverWait(getDriver(), Duration.ofSeconds(15));

// Wait until payment method radio button is visible and clickable
        WebElement paymentOption = waitTime.until(
                ExpectedConditions.elementToBeClickable(loginPage.payment_method)
        );

        loginPage.selectRadioButton(loginPage.payment_method);
        Thread.sleep(2000);

    }

    @Test(priority = 2, description = " logout from account")
    public void logoutFromAccount() {
        testLoginWithValidCredentials();
        loginPage.clickOnElement(loginPage.my_account_btn);
        loginPage.clickOnElement(loginPage.logout_btn);

    }


}