package testes;


import org.testng.Assert;
import org.testng.annotations.Test;


import pages.CartPage;
import pages.loginpage;
import pages.ProductsPage;

public class Task1_FilterAndAddToCartTest extends Baseclass {

    @Test
    public void verifyCheapestProductInCart() {

        loginpage login = new loginpage(driver);
        ProductsPage product = new ProductsPage(driver);
        CartPage cart = new CartPage(driver);
  
        login.login();
        
        product.selectSortOption("Price (low to high)");
        String expectedName = product.getFirstProductName();
        String expectedPrice = product.getFirstProductPrice();
        product.addFirstProductToCart();
        cart.openCart();

        Assert.assertEquals(cart.getCartProductName(), expectedName);

        Assert.assertEquals(cart.getCartProductPrice(), expectedPrice);

        Assert.assertEquals(cart.getQuantity(), "1");

        System.out.println("Task 1 Passed");
    }
}