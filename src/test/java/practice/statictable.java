package practice;
import java.awt.Checkbox;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class statictable {
	
	public static void main(String[] args) throws InterruptedException {
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");

	WebElement table = driver.findElement(By.xpath("//table[@id='productTable']"));

	List<WebElement> rows = table.findElements(By.tagName("tr"));
	System.out.println(rows.size());

	for(int i=1;i<rows.size();i++) {
	List<WebElement> cols =rows.get(i).findElements(By.tagName("td"));
	System.out.println("row = "+i+" - cols = "+cols.size());
	Thread.sleep(2000);
	for(int j=0;j<cols.size();j++) {
	if(i==4&&j==3) {
	// WebElement Checkbox=cols.get(j).findElement(By.xpath("//td[text()='Smartwatch']//following-sibling::td//input[@type='checkbox']"));
	// Checkbox.click();
	cols.get(j).findElement(By.xpath(".//input[@type='checkbox']")).click();
	Thread.sleep(2000);
	}
	}
	}
	}

	}


