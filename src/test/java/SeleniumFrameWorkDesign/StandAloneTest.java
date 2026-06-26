package SeleniumFrameWorkDesign;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import MYLAKE.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		driver.get("https://rahulshettyacademy.com/client/#/auth/login");

		// Login Page
		String userEmail = "studentn@gmail.com";
		String userPassword = "Student@1";
		LandingPage loginPage=new LandingPage(driver);
		driver.findElement(By.id("userEmail")).sendKeys(userEmail);
		driver.findElement(By.id("userPassword")).sendKeys(userPassword);
		driver.findElement(By.id("login")).click();

		// Dashboard

		String reqProduct = "ZARA COAT 3";
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		List<WebElement> AvailableProducts = driver.findElements(By.cssSelector(".mb-3"));
		WebElement foundProduct = AvailableProducts.stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(reqProduct))
				.findFirst().orElse(null);
		foundProduct.findElement(By.cssSelector(".card-body button:last-of-type")).click();

		// Toaster msg
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		// Loading screen
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));

		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();

		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));

		boolean mathch = cartProducts.stream().anyMatch(cart -> cart.getText().equalsIgnoreCase(reqProduct));

		Assert.assertTrue(mathch);

		driver.findElement(By.cssSelector(".totalRow button")).click();

		Actions act = new Actions(driver);
		act.sendKeys(driver.findElement(By.cssSelector("input[placeholder='Select Country']")), "india").build()
				.perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-item")));
		List<WebElement> options = driver.findElements(By.cssSelector(".ta-item"));
		options.get(1).click(); // Clicks the 2nd option

		driver.findElement(By.cssSelector(".action__submit ")).click();

		String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));


		//driver.close();
	}

}
