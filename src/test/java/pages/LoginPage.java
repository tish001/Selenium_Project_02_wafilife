package pages;

import pages.BasePage;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    public By email_input_box = By.xpath("//input[@id='username']");
    public By password_input_box = By.xpath("//input[@id='password']");
    public By login_btn = By.xpath("//input[@name='login']");
    public By lekhok_Btn = By.xpath("//span[contains(text(),'লেখক')]");
    public By nextPage_btn = By.xpath("//a[@class='next page-numbers']");
    public By error_msg = By.xpath("///li[contains(text(),'The password you entered for the email address')]");
    public By selectAuthor_btn = By.xpath("//h3[normalize-space()='Manjula Chaudhary']");
    public By bookDetails_btn = By.xpath("//div[@class='product_thumbnail_wrapper']//a");
    public By order_btn = By.xpath("//div[@class='body-wrapper']//button[2]");
    public By modalAppear = By.cssSelector("div.modal-dialog.body-wrapper");
    public By orderComplete_btn = By.xpath("//a[contains(@class,'checkout-link') and contains(span,'অর্ডার সম্পন্ন করুন')]");
    public By edited_name_field = By.xpath("//input[@id='billing_first_name']");
    public By district_path = By.xpath("//select[@id='billing_state']");
    public By subDistrict_path = By.xpath("//select[@id='billing_area']");
    public By address = By.id("billing_address_1");
    public By other_info = By.id("order_comments");
    public By ship_to_office = By.id("ship_to_office");
    public By gift_paper = By.id("gift_paper");
    public By payment_method = By.id("payment_method_bkash");

    public By ship_to_different_address = By.name("ship_to_different_address");
    public By my_account_btn = By.xpath("//div[@class='login-links']//a[@title='আমার অ্যাকাউন্ট'][contains(text(),'আমার অ্যাকাউন্ট')]");
    public By logout_btn = By.xpath("//li[@class='woocommerce-MyAccount-navigation-link woocommerce-MyAccount-navigation-link--customer-logout']");
    public String username = "ditatic135@fintehs.com";
    public String password = "12345678";
    public String edit_name = "Tahmina";
    public String district = "Cumilla";
    public String subdistrict = "তিতাস";
    public String full_address = "34c sheuly buliding, cumilla shodor";
    public String oder_comments = "give fast delivery and make sure the color and size okay";


}
