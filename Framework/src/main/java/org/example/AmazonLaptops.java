package org.example;

import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;



public class AmazonLaptops {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		
		driver.findElement(By.xpath("//span[@class='a-button a-button-primary a-span12']")).click();
		
		driver.findElement(By.xpath("//input [@id ='twotabsearchtextbox']")).sendKeys("laptop");
		
		driver.findElement(By.xpath("//input [@type ='submit']")).click();
		
		List<WebElement> laptops = driver.findElements(By.xpath("//div[@class = '_bGlmZ_content_2bI1X _bGlmZ_disablePointers_g5_FI']"));
		
		System.out.println("sponserd laptops that are displayed:");
		
		for(int i =0; i<3 && i < laptops.size(); i++) {
			System.out.println((i+1) + ". "+ laptops.get(i).getText());
			
		}
		
		
		
		

	}

}
