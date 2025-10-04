package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {
    private WebDriver driver;

    private By searchBox = By.id("search_product");
    private By searchButton = By.id("submit_search");
    private By firstProduct = By.xpath("(//a[contains(text(),'View Product')])[1]");
    private By addToCartFirstProduct = By.xpath("(//a[@class='btn btn-default add-to-cart'])[1]");
    private By continueShoppingButton = By.xpath("//button[contains(text(),'Continue Shopping')]");
    private By viewCartButton = By.xpath("//u[contains(text(),'View Cart')]");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchProduct(String productName) {
        driver.findElement(searchBox).sendKeys(productName);
        driver.findElement(searchButton).click();
    }

    public void openFirstProductDetails() {
        driver.findElement(firstProduct).click();
    }

    public void addFirstProductToCart() {
        driver.findElement(addToCartFirstProduct).click();
    }

    public void clickContinueShopping() {
        driver.findElement(continueShoppingButton).click();
    }

    public void clickViewCart() {
        driver.findElement(viewCartButton).click();
    }
}
