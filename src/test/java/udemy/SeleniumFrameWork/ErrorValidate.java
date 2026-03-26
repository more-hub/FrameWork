package udemy.SeleniumFrameWork;
import org.testng.annotations.Test;
import java.util.List;
import org.openqa.selenium.WebElement;
import POM.LoginPage;
import POM.ProductCatlog;
import POM.TestComponents.Base;

public class ErrorValidate extends Base {

	@Test(priority = 1)
	public void action() throws InterruptedException {
		LoginPage lg = new LoginPage(driver);
		lg.loginApp("more@gmail.com", "Amrut");
//		lg.errormsg();
	}
	
	@Test(priority = 2)
	public void action23() {
		LoginPage lg = new LoginPage(driver);
		ProductCatlog pg = lg.loginApp("more@gmail.com", "Amrut");

//		ProductCatlog pg = new ProductCatlog(driver);(vrti declare kel ahe ani logine page mde object)
		List<WebElement> prod = pg.getproduct();
		pg.getProductName("ZARA COAT 3");
		pg.addToCard();
	
}
}