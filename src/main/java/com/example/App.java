package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class App {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");

        driver.manage().window().maximize();

        driver.findElement(By.name("q")).sendKeys("DevOps Lab");

        Thread.sleep(2000);

        driver.findElement(By.name("q")).submit();

        System.out.println("Google Search Executed Successfully");

        Thread.sleep(5000);

        driver.quit();
    }
}
