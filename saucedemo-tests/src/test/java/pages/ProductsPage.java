package pages;


import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public class ProductsPage {
    WebDriver driver;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }
    By sortDropdown = By.className("product_sort_container");
    By productNames =By.className("inventory_item_name");
    By productPrices =By.className("inventory_item_price");
    By addToCartButtons =By.xpath("//button[contains(text(),'Add to cart')]");
     public void selectSortOption(String option) {
        Select select = new Select(driver.findElement(sortDropdown));
        select.selectByVisibleText(option);
    }
    public String getFirstProductName() {
       return driver.findElements(productNames).get(0).getText();
    }
    public String getFirstProductPrice() {
        return driver.findElements(productPrices) .get(0).getText();
    }
    public void addFirstProductToCart() {
        driver.findElements(addToCartButtons) .get(0).click();
    }
    public List<String> getFirstThreeProducts() {
        List<String> list = new ArrayList<>();       
        List<WebElement> products = driver.findElements(productNames);

        for(int i=0;i<3;i++) {

            list.add(products.get(i).getText());
        } return list;
    }
    public List<String> getFirstThreePrices() {
        List<String> list = new ArrayList<>();

        List<WebElement> prices = driver.findElements(productPrices);

        for(int i=0;i<3;i++) {
            list.add(prices.get(i).getText());
        }return list;
    }
    
    public String getThirdProductName() {
        return driver.findElements(productNames).get(2).getText();
    }
    public String getThirdProductPrice() {
        return driver.findElements(productPrices).get(2).getText();
    }
    public void addThirdProductToCart() {
        driver.findElements(addToCartButtons).get(2).click();
    }
    
}