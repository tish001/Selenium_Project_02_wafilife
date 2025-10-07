package pages;

import org.openqa.selenium.By;

public class HomePage extends BasePage{
    String url = "https://www.wafilife.com/";

    public By login_signup_btn = By.xpath("//a[@title='আমার অ্যাকাউন্ট'][contains(text(),'লগইন / রেজিস্টার')]");
    public By logout_btn = By.xpath("//li[@class='woocommerce-MyAccount-navigation-link woocommerce-MyAccount-navigation-link--customer-logout']");

    public String title = "Buy Islamic Books - Online Book Shop in Bangladesh | Wafilife";

    public void loadHomePage(){
        loadAPage(url);
    }
}