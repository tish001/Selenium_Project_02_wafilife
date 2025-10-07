package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static utilities.DriverSetup.getDriver;

public class BasePage {
    public WebElement getElement(By locator) {
        return getDriver().findElement(locator);
    }

    public void clickOnElement(By locator) {
        getElement(locator).click();
    }

    public void writeOnElement(By locator, String text) {
        getElement(locator).sendKeys(text);
    }

    public boolean isVisible(By locator) {
        return getElement(locator).isDisplayed();
    }

    public void loadAPage(String url) {
        getDriver().get(url);
    }

    public String getPageTitle() {
        return getDriver().getTitle();
    }

    public void clearAndWriteOnElement(By locator, String text) {
        WebElement element = getElement(locator);
        element.clear();
        element.sendKeys(text);
    }

    public void hoverOverElement(By locator) {
        Actions actions = new Actions(getDriver());
        actions.moveToElement(getElement(locator)).perform();
    }

    public void navigateBack() {
        getDriver().navigate().back();
    }

    public void navigateForward() {
        getDriver().navigate().forward();

    }

    public void refreshPage() {
        getDriver().navigate().refresh();
    }

    public void selectFromDropdown(By locator, String optionText) {
        Select dropdown = new Select(getElement(locator));
        dropdown.selectByVisibleText(optionText);

    }

    public String getBackgroundColor(By locator) {
        return getElement(locator).getCssValue("background-color");
    }

    public void selectRadioButton(By locator) {
        WebElement radioButton = getElement(locator);
        if (!radioButton.isSelected()) {
            radioButton.click();
        }
    }

    public boolean isRadioButtonSelected(By locator) {
        return getElement(locator).isSelected();
    }
    public boolean isRadioButtonVisible(By locator) {
        return getElement(locator).isDisplayed();
    }
public void checkBoxClick(By locator)
{
    WebElement checkbox=getElement(locator);
    if(!checkbox.isSelected())
    {
        checkbox.click();
    }
}
    public void scrollByAmount(int x, int y) {
        Actions actions = new Actions(getDriver());
        actions.scrollByAmount(x, y).perform();
    }

}