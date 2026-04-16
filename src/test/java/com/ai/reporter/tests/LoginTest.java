package com.ai.reporter.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.openqa.selenium.By;

import com.ai.reporter.base.BaseTest;
import com.ai.reporter.listeners.TestResultListener;

@Listeners(TestResultListener.class)
public class LoginTest extends BaseTest {

 @Test
 public void loginTest(){

  driver.get("https://www.saucedemo.com/");

  driver.findElement(By.id("user-name"))
        .sendKeys("standard_user");

  driver.findElement(By.id("password"))
        .sendKeys("secret_sauce");

  driver.findElement(By.id("login-button"))
        .click();

  // Verify successful login
  Assert.assertTrue(
   driver.getCurrentUrl().contains("inventory"),
   "Login successful test failed"
  );

 }

 @Test
 public void loginTest1(){

  driver.get("https://www.saucedemo.com/");

  driver.findElement(By.id("user-name"))
        .sendKeys("standard_user");

  driver.findElement(By.id("password"))
        .sendKeys("wrong_password");

  driver.findElement(By.id("login-button"))
        .click();

  // Force failure intentionally
  Assert.assertTrue(
   driver.getCurrentUrl().contains("inventory"),
   "Login failure scenario captured"
  );

 }

}