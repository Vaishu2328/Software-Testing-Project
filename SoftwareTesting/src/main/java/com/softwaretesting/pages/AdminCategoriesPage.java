package com.softwaretesting.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

/** Page object template: add @FindBy elements and action methods here. */
public class AdminCategoriesPage {

	private WebDriver driver;

	public AdminCategoriesPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

}
