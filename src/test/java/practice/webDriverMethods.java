package practice;

import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class webDriverMethods {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		//get
		driver.get("https://www.google.com/");
		//manage
		driver.manage().window().maximize();
		
		//switchTo
		//driver.switchTo().newWindow(WindowType.TAB);
		
		/*//navigate and it four types
		//driver.navigate().to("https://www.instagram.com");
		driver.navigate().forward();
		driver.navigate().back();
		driver.navigate().refresh();
		*/
		
		//manage
		//driver.manage().window().minimize();
		
		//getCurrentUrl
		System.out.println("--------------------getCurrentUrl--------------------------");
		String url = driver.getCurrentUrl();
		System.out.println(url);
		
		
		//getPageSource
		System.out.println("------------------------getpageSource------------------------");
		String page = driver.getPageSource();
		System.out.println(page);
		
		
		//getTitle
		System.out.println("-----------------getTitle------------------");
		String title = driver.getTitle();
		System.out.println(title);
		
		
		//findElement
		System.out.println("--------------------findelement--------------------");
		 WebElement link= driver.findElement(By.linkText("Gmail"));
		 link.click();
		 
		 
		 //findElements
		 System.out.println("--------------------------findelements--------------------------");
		 List<WebElement> multiple = driver.findElements(By.tagName("a"));
		 int size = multiple.size();
		 System.out.println("the size of elements :"+size);
		 for(WebElement length:multiple) {
			 String text = length.getText();
			 System.out.println(text);
		}
	}
}

