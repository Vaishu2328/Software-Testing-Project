package com.softwaretesting.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

/** Page object template: add @FindBy elements and action methods here. */
public class PrivacyPolicyPage {

	private WebDriver driver;

	public PrivacyPolicyPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

}
