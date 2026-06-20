package testes;

import org.testng.annotations.Test;


import pages.ProductsPage;
import pages.loginpage;

public class task3 extends Baseclass  {

	@Test
	public void ThirdProduct() {

	    loginpage login = new loginpage(driver);
	    ProductsPage product = new ProductsPage(driver);

	    login.login();

	    product.selectSortOption("Price (low to high)");

	    String productName = product.getThirdProductName();
	    String productPrice = product.getThirdProductPrice();

	    System.out.println("Product Name: " + productName);
	    System.out.println("Product Price: " + productPrice);
	}
        
        
 }       

