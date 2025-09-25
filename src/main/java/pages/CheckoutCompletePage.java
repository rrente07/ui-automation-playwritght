package pages;

import base.BasePage;
import com.microsoft.playwright.Page;

public class CheckoutCompletePage extends BasePage {

    public CheckoutCompletePage(Page page) {
        super(page);
    }

    public boolean isOrderComplete() {
        return page.textContent(".complete-header").equals("Thank you for your order!");
    }
}