package com.softwaretesting.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

/** Page object template: add @FindBy elements and action methods here. */
public class AdminUserFormPage {

	private WebDriver driver;

	public AdminUserFormPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

}
