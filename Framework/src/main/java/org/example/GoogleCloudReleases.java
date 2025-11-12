package org.example;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleCloudReleases {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		//Launch URL
		driver.get("https://cloud.google.com/release-notes");
		
		
		//Get all date sections
		List<WebElement> dates = driver.findElements(By.xpath("//h2"));
		
		//Only first 3 date section
		int latestDate = 3;
		if (dates.size() < 3) {
			latestDate = dates.size();
		}
		
		//Iterate through each date
		for (int i = 0; i < latestDate; i++) {
			WebElement dateElement = dates.get(i);
			String date = dateElement.getText().trim();
			System.out.println(date);
		}
		
		// List<WebElement> features = driver.findElements(By.xpath("//section/h2/following-sibling::div[contains(@class,'release-feature')]"));
		//List<WebElement> features = driver.findElements(By.xpath("//div[contains(@class,'release-feature')][preceding-sibling::h2[1]]"));
		List<WebElement> features = driver.findElements(By.xpath("//div[contains(@class,'release-feature')]"));
		
		/*
		 * if(features.isEmpty()) { System.out.println("There is no FEATURE found"); }
		 */
		
		 for(WebElement feature : features) {
			 List<WebElement> paras = feature.findElements(By.tagName("p"));

             for (WebElement para : paras) {
                 String text = para.getText().trim();
                 System.out.println("FEATURE: " + text);
		 }

	}

}
}
