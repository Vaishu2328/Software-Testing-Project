package com.softwaretesting.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/** Footer shown at the bottom of every page (7 elements). */
public class FooterComponent {

	private WebDriver driver;

	/** "Learn & Explore" section that holds the three links below it. */
	@FindBy(xpath = "//div[@data-test='footer-explore']")
	private WebElement exploreSection;

	/** Opens https://onlinecourses.testsmith.io */
	@FindBy(xpath = "//a[@data-test='footer-learn-courses']")
	private WebElement learnTestAutomationLink;

	/** Opens https://api-spector.dev */
	@FindBy(xpath = "//a[@data-test='footer-learn-spector']")
	private WebElement apiSpectorLink;

	/** Opens the project's GitHub repository. */
	@FindBy(xpath = "//a[@data-test='footer-learn-github']")
	private WebElement gitHubLink;

	@FindBy(xpath = "//a[@href='/privacy']")
	private WebElement privacyPolicyLink;

	/** Image credit, opens unsplash.com/@barnimages */
	@FindBy(xpath = "//a[contains(@href,'barnimages')]")
	private WebElement barnImagesLink;

	/** Image credit, opens unsplash.com/photos/... */
	@FindBy(xpath = "//a[contains(@href,'unsplash.com/photos')]")
	private WebElement unsplashLink;

	public FooterComponent(WebDriver driver) {
		this.setDriver(driver);
		PageFactory.initElements(driver, this);
	}

	// ---------- Getters ----------
	public WebElement getExploreSection() { return exploreSection; }
	public WebElement getLearnTestAutomationLink() { return learnTestAutomationLink; }
	public WebElement getApiSpectorLink() { return apiSpectorLink; }
	public WebElement getGitHubLink() { return gitHubLink; }
	public WebElement getPrivacyPolicyLink() { return privacyPolicyLink; }
	public WebElement getBarnImagesLink() { return barnImagesLink; }
	public WebElement getUnsplashLink() { return unsplashLink; }

	// ---------- Actions ----------
	public void clickPrivacyPolicy() {
		privacyPolicyLink.click();
	}

	/** External links open in a new tab, so switch windows after these. */
	public void clickLearnTestAutomation() {
		learnTestAutomationLink.click();
	}

	public void clickApiSpector() {
		apiSpectorLink.click();
	}

	public void clickGitHub() {
		gitHubLink.click();
	}

	public WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}

}
