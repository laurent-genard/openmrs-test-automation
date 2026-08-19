package org.example.openmrs.pages.locators;

import org.openqa.selenium.By;

public class HomePageLocators {

    public static By welcomeMessage() {
        return By.xpath("//*[@id='content']//*[@class='webappName']/parent::div");
    }
}
