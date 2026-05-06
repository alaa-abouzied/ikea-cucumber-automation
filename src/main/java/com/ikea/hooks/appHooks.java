package com.ikea.hooks;

import com.ikea.factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class appHooks {

    public static WebDriver driver;
    public DriverFactory df=new DriverFactory();

    @Before
    public void setup(){
        driver = df.initDriver();
        driver.get("https://www.ikea.com/eg/en/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @After
    public void tearDown(){
        driver.quit();
    }

}
