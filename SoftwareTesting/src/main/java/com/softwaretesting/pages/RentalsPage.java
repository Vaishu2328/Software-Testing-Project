package com.softwaretesting.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/** Rentals page: https://practicesoftwaretesting.com/rentals (4 elements). */
public class RentalsPage {

	private WebDriver driver;

	/** "Rentals". */
	@FindBy(xpath = "//h1[@data-test='page-title']")
	private WebElement pageTitle;

	/** One card per rental product (Excavator, Bulldozer, Crane); click opens /product/{id}. */
	@FindBy(xpath = "//div[starts-with(@data-test,'product-')]")
	private List<WebElement> rentalCards;

	@FindBy(xpath = "//h5[@class='card-title']")
	private List<WebElement> cardTitles;

	@FindBy(xpath = "//p[@class='card-text']")
	private List<WebElement> cardDescriptions;

	public RentalsPage(WebDriver driver) {
		this.setDriver(driver);
		PageFactory.initElements(driver, this);
	}

	// ---------- Getters ----------
	public WebElement getPageTitle() { return pageTitle; }
	public List<WebElement> getRentalCards() { return rentalCards; }
	public List<WebElement> getCardTitles() { return cardTitles; }
	public List<WebElement> getCardDescriptions() { return cardDescriptions; }

	// ---------- Actions ----------
	public void clickRental(int index) {
		rentalCards.get(index).click();
	}

	/** Clicks the rental whose title matches, e.g. "Excavator". */
	public void clickRental(String title) {
		for (WebElement t : cardTitles) {
			if (t.getText().trim().equalsIgnoreCase(title)) {
				t.click();
				return;
			}
		}
		throw new IllegalArgumentException("No rental named: " + title);
	}

	public WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}

}
