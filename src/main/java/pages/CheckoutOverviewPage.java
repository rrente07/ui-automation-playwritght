package pages;

import base.BasePage;
import com.microsoft.playwright.Page;

public class CheckoutOverviewPage extends BasePage {

    private String finishButton = "#finish";

    public CheckoutOverviewPage(Page page) {
        super(page);
    }

    public void finishOrder() {
        page.click(finishButton);
    }
}
