package base;

import com.microsoft.playwright.Page;

public class BasePage {

    // Protected attribute that holds the Page instance
    // Child classes can access it directly
    protected Page page;


    // Constructor that receives the Page instance from tests or browser contexts
    // Allows all subclasses to use the same Page object
    public BasePage(Page page) {
        this.page = page;
    }
}