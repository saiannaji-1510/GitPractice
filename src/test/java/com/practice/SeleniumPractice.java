package com.practice;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v140.filesystem.model.File;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

import java.lang.reflect.Array;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SeleniumPractice  {
    public static void main(String[] args) throws InterruptedException {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.get("https://demoqa.com/");
	  driver.manage().window().maximize();
	  driver.navigate().forward();
	 
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

	  WebElement element = wait.until(
			    ExpectedConditions.elementToBeClickable(
			        By.xpath("//h5[contains(text(),'Elements')]/ancestor::div[contains(@class,'card')]")
			    )
			);

			element.click();
	 
	 
	  } 
}


