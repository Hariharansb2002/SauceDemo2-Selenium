package testes;

import java.util.List;

import org.testng.annotations.Test;


import pages.loginpage;
import pages.ProductsPage;

public class Task2_LogicExtractionByHeaderTest extends Baseclass {

    @Test
    public void extractFirstThreeProducts() {

        loginpage login = new loginpage(driver);
        ProductsPage product = new ProductsPage(driver);
        login.login();
        product.selectSortOption("Name (Z to A)");
        List<String> products =  product.getFirstThreeProducts();
        List<String> prices =product.getFirstThreePrices();

        System.out.println("First 3 Products After Sorting");

        for(int i=0;i<products.size();i++) {

            System.out.println(products.get(i)+ prices.get(i));
        }
    }
}