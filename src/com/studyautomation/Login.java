package com.studyautomation;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {

	public static void main(String[] args) throws InterruptedException {
	
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.riverisland.com/women");
		
		Thread.sleep(4000);
       WebElement buttonElement= driver.findElement(By.name("accept-all"));
        
       JavascriptExecutor jse = (JavascriptExecutor)driver;
       jse.executeScript("arguments[0].scrollIntoView()", buttonElement);
       buttonElement.click();
       
      
       driver.findElement(By.xpath("//*[@id=\"shop__menu\"]/div/div/div[2]/a")).click();  
       
   
     driver.close();
		

	}

}
