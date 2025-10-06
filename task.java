package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class task {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com");
        driver.findElement(By.partialLinkText("Register")).click();
        driver.findElement(By.id("gender-male")).click();
        driver.findElement(By.name("FirstName")).sendKeys("mohamed");
        driver.findElement(By.xpath("//input[@id=\"LastName\"]")).sendKeys("selem");
        driver.findElement(By.cssSelector("input[name=\"Email\"]")).sendKeys("mohamed.ayman2995@gmail.com");

    }
}
