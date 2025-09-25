package pages;

import base.BasePage;
import com.microsoft.playwright.Page;

public class CartPage extends BasePage {

    private String checkoutButton = "#checkout";

    public CartPage(Page page) {
        super(page);
    }

    public boolean isLoaded() {
        return page.textContent(".title").equals("Your Cart");
    }

    public void checkout() {
        page.click(checkoutButton);
    }
}