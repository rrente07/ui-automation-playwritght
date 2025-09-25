package pages;

import base.BasePage;
import com.microsoft.playwright.Page;

public class CheckoutPage extends BasePage {

    private String firstName = "#first-name";
    private String lastName  = "#last-name";
    private String zipCode   = "#postal-code";
    private String continueBtn = "#continue";

    public CheckoutPage(Page page) {
        super(page);
    }

    public void fillUserInfo(String fname, String lname, String zip) {
        page.fill(firstName, fname);
        page.fill(lastName, lname);
        page.fill(zipCode, zip);
        page.click(continueBtn);
    }
}
