package calculator;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class BasicCalculations {
 //inside class
	WebDriver driver;
	By num1 = By.xpath("//input[@id=\"number1Field\"]");
	By num2 = By.xpath("//input[@id=\"number2Field\"]");
	By calculate = By.xpath("//input[@id=\"calculateButton\"]");
	By ans = By.xpath("//input[@id=\"numberAnswerField\"]");
	By build  = By.id("selectBuild");
	By operator = By.id("selectOperationDropdown");
	@BeforeTest
	public void launchSite() {
 		driver = new ChromeDriver();
		 driver.get("https://testsheepnz.github.io/BasicCalculator.html");
		System.out.println("Before Test");
	}
	
	@Test
	public void verifyAdditionWorksinBuild1()
	{
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(0);
		 driver.findElement(num1).sendKeys("20");;
		 driver.findElement(num2).sendKeys("10");;
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "30";
		Assert.assertEquals(actualAns, expectedAns);
		
	}
	
	
	@Test
	public void verifySubstractionWorksinBuild1() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(1);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(1);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "10";
		Assert.assertEquals(actualAns, expectedAns);
		
	}
	
	@Test
	
public void verifyMultiplyWorksinBuild1() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(2);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(2);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "200";
		Assert.assertEquals(actualAns, expectedAns);
		
		
	}
	
	@Test
public void verifyDivideWorksinBuild1() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(3);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(3);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "2";
		Assert.assertEquals(actualAns, expectedAns);
		
		
	}
	
	@Test
public void verifyConcatWorksinBuild1() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(4);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(4);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "2010";
		Assert.assertEquals(actualAns, expectedAns);
		
		
	}
	
	@Test
	public void verifyAdditionWorksinBuild2()
	{
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(0);
		 driver.findElement(num1).sendKeys("20");;
		 driver.findElement(num2).sendKeys("10");;
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "30";
		Assert.assertEquals(actualAns, expectedAns);
		
	}
	
	
	@Test
	public void verifySubstractionWorksinBuild2() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(1);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(1);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "10";
		Assert.assertEquals(actualAns, expectedAns);
		
	}
	
	@Test
	
public void verifyMultiplyWorksinBuild2() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(2);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(2);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "200";
		Assert.assertEquals(actualAns, expectedAns);
		
		
	}
	
	@Test
public void verifyDivideWorksinBuild2() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(3);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(3);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "2";
		Assert.assertEquals(actualAns, expectedAns);
		
		
	}
	
	@Test
public void verifyConcatWorksinBuild2() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(4);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(4);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "2010";
		Assert.assertEquals(actualAns, expectedAns);
		
		
	}
	@Test
	public void verifyAdditionWorksinBuild3()
	{
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(0);
		 driver.findElement(num1).sendKeys("20");;
		 driver.findElement(num2).sendKeys("10");;
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "30";
		Assert.assertEquals(actualAns, expectedAns);
		
	}
	
	
	@Test
	public void verifySubstractionWorksinBuild3() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(1);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(1);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "10";
		Assert.assertEquals(actualAns, expectedAns);
		
	}
	
	@Test
	
public void verifyMultiplyWorksinBuild3() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(2);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(2);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "200";
		Assert.assertEquals(actualAns, expectedAns);
		
		
	}
	
	@Test
public void verifyDivideWorksinBuild3() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(3);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(3);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "2";
		Assert.assertEquals(actualAns, expectedAns);
		
		
	}
	
	@Test
public void verifyConcatWorksinBuild3() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(4);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(4);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "2010";
		Assert.assertEquals(actualAns, expectedAns);
		
		
	}
	@Test
	public void verifyAdditionWorksinBuild4()
	{
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(0);
		 driver.findElement(num1).sendKeys("20");;
		 driver.findElement(num2).sendKeys("10");;
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "30";
		Assert.assertEquals(actualAns, expectedAns);
		
	}
	
	
	@Test
	public void verifySubstractionWorksinBuild4() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(1);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(1);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "10";
		Assert.assertEquals(actualAns, expectedAns);
		
	}
	
	@Test
	
public void verifyMultiplyWorksinBuild4() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(2);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(2);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "200";
		Assert.assertEquals(actualAns, expectedAns);
		
		
	}
	
	@Test
public void verifyDivideWorksinBuild4() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(3);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(3);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "2";
		Assert.assertEquals(actualAns, expectedAns);
		
		
	}
	
	@Test
public void verifyConcatWorksinBuild4() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(4);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(4);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "2010";
		Assert.assertEquals(actualAns, expectedAns);
		
		
	}
	@Test
	public void verifyAdditionWorksinBuild5()
	{
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(0);
		 driver.findElement(num1).sendKeys("20");;
		 driver.findElement(num2).sendKeys("10");;
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "30";
		Assert.assertEquals(actualAns, expectedAns);
		
	}
	
	
	@Test
	public void verifySubstractionWorksinBuild5() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(1);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(1);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "10";
		Assert.assertEquals(actualAns, expectedAns);
		
	}
	
	@Test
	
public void verifyMultiplyWorksinBuild5() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(2);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(2);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "200";
		Assert.assertEquals(actualAns, expectedAns);
		
		
	}
	
	@Test
public void verifyDivideWorksinBuild5() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(3);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(3);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "2";
		Assert.assertEquals(actualAns, expectedAns);
		
		
	}
	
	@Test
public void verifyConcatWorksinBuild5() {
		
		WebElement build1 = driver.findElement(build);
		Select s1 = new Select(build1);
		s1.selectByIndex(4);
		 driver.findElement(num1).sendKeys("20");
		 driver.findElement(num2).sendKeys("10");
		 WebElement sub = driver.findElement(operator);
		 Select s2 = new Select(sub);
		 s2.selectByIndex(4);
		driver.findElement(calculate).click();
		WebElement ans1 = driver.findElement(ans);
		String actualAns = ans1.getAttribute("value");
		String expectedAns = "2010";
		Assert.assertEquals(actualAns, expectedAns);
		
		
	}
	
}
