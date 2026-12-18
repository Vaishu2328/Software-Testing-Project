package com.softwaretesting.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

/**
 * Category page, shared by all four categories:
 * /category/hand-tools, /category/power-tools, /category/other, /category/special-tools
 * (14 elements from the sheet + 2 found on the live site: eco badges, no-products message).
 */
public class CategoryPage {

	private WebDriver driver;

	// ---------- Heading ----------
	/** e.g. "Category: Hand Tools". */
	@FindBy(xpath = "//h2[@data-test='page-title']")
	private WebElement pageTitle;

	// ---------- Sort and filters ----------
	@FindBy(xpath = "//select[@data-test='sort']")
	private WebElement sortDropdown;

	@FindBy(xpath = "//input[starts-with(@data-test,'category-')]")
	private List<WebElement> categoryCheckboxes;

	@FindBy(xpath = "//input[starts-with(@data-test,'brand-')]")
	private List<WebElement> brandCheckboxes;

	@FindBy(xpath = "//input[@data-test='eco-friendly-filter']")
	private WebElement ecoFriendlyCheckbox;

	// ---------- Product cards ----------
	@FindBy(xpath = "//a[starts-with(@data-test,'product-')]")
	private List<WebElement> productCards;

	@FindBy(xpath = "//h5[@data-test='product-name']")
	private List<WebElement> productNames;

	@FindBy(xpath = "//span[@data-test='product-price']")
	private List<WebElement> productPrices;

	@FindBy(xpath = "//div[@data-test='co2-rating-badge']")
	private List<WebElement> co2RatingBadges;

	/** Green "ECO" badge on eco-friendly products (seen on /category/other). */
	@FindBy(xpath = "//span[@data-test='eco-badge']")
	private List<WebElement> ecoBadges;

	@FindBy(xpath = "//span[@data-test='out-of-stock']")
	private WebElement outOfStockLabel;

	@FindBy(xpath = "//button[@data-test='compare-btn']")
	private List<WebElement> compareBtns;

	/** "There are no products found." (seen on /category/special-tools). */
	@FindBy(xpath = "//div[@data-test='category-empty']")
	private WebElement noProductsMessage;

	// ---------- Pagination (only when the category has more than one page) ----------
	@FindBy(xpath = "//button[@data-test='pagination-prev']")
	private WebElement previousPageBtn;

	@FindBy(xpath = "//ul[@class='pagination']//button[starts-with(@aria-label,'Page-')]")
	private List<WebElement> pageNumberBtns;

	@FindBy(xpath = "//button[@data-test='pagination-next']")
	private WebElement nextPageBtn;

	public CategoryPage(WebDriver driver) {
		this.setDriver(driver);
		PageFactory.initElements(driver, this);
	}

	// ---------- Getters ----------
	public WebElement getPageTitle() { return pageTitle; }
	public WebElement getSortDropdown() { return sortDropdown; }
	public List<WebElement> getCategoryCheckboxes() { return categoryCheckboxes; }
	public List<WebElement> getBrandCheckboxes() { return brandCheckboxes; }
	public WebElement getEcoFriendlyCheckbox() { return ecoFriendlyCheckbox; }
	public List<WebElement> getProductCards() { return productCards; }
	public List<WebElement> getProductNames() { return productNames; }
	public List<WebElement> getProductPrices() { return productPrices; }
	public List<WebElement> getCo2RatingBadges() { return co2RatingBadges; }
	public List<WebElement> getEcoBadges() { return ecoBadges; }
	public WebElement getOutOfStockLabel() { return outOfStockLabel; }
	public List<WebElement> getCompareBtns() { return compareBtns; }
	public WebElement getNoProductsMessage() { return noProductsMessage; }
	public WebElement getPreviousPageBtn() { return previousPageBtn; }
	public List<WebElement> getPageNumberBtns() { return pageNumberBtns; }
	public WebElement getNextPageBtn() { return nextPageBtn; }

	// ---------- Actions ----------
	public String getPageTitleText() {
		return pageTitle.getText();
	}

	/** Visible text, e.g. "Name (A - Z)" or "Price (Low - High)". */
	public void sortBy(String visibleText) {
		new Select(sortDropdown).selectByVisibleText(visibleText);
	}

	public void filterEcoFriendly() {
		ecoFriendlyCheckbox.click();
	}

	public void clickProduct(int index) {
		productCards.get(index).click();
	}

	public void addToCompare(int index) {
		compareBtns.get(index).click();
	}

	public void goToNextPage() {
		nextPageBtn.click();
	}

	public void goToPreviousPage() {
		previousPageBtn.click();
	}

	public void goToPage(int pageNumber) {
		pageNumberBtns.get(pageNumber - 1).click();
	}

	public WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}

}
