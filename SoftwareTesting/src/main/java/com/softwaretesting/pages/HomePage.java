package com.softwaretesting.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

/** Home page: https://practicesoftwaretesting.com/ (28 elements). */
public class HomePage {

	private WebDriver driver;

	// ---------- Heading ----------
	@FindBy(xpath = "//h1")
	private WebElement pageHeading;

	// ---------- Sort and filters ----------
	@FindBy(xpath = "//select[@data-test='sort']")
	private WebElement sortDropdown;

	@FindBy(xpath = "//span[contains(@class,'ngx-slider-pointer-min')]")
	private WebElement priceMinSlider;

	@FindBy(xpath = "//span[contains(@class,'ngx-slider-pointer-max')]")
	private WebElement priceMaxSlider;

	@FindBy(xpath = "//span[contains(@class,'ngx-slider-model-value')]")
	private WebElement priceMinValue;

	@FindBy(xpath = "//span[contains(@class,'ngx-slider-model-high')]")
	private WebElement priceMaxValue;

	@FindBy(xpath = "//input[starts-with(@data-test,'category-')]")
	private List<WebElement> categoryCheckboxes;

	@FindBy(xpath = "//input[starts-with(@data-test,'brand-')]")
	private List<WebElement> brandCheckboxes;

	@FindBy(xpath = "//input[@data-test='eco-friendly-filter']")
	private WebElement ecoFriendlyCheckbox;

	// ---------- Search ----------
	@FindBy(xpath = "//input[@data-test='search-query']")
	private WebElement searchTextField;

	@FindBy(xpath = "//button[@data-test='search-reset']")
	private WebElement searchResetBtn;

	@FindBy(xpath = "//button[@data-test='search-submit']")
	private WebElement searchBtn;

	/** Shown after a search. */
	@FindBy(xpath = "//h3[@data-test='search-caption']")
	private WebElement searchCaption;

	/** Shown after a search. */
	@FindBy(xpath = "//span[@data-test='search-term']")
	private WebElement searchTerm;

	/** Shown after a search, e.g. "4 products found for 'plier'". */
	@FindBy(xpath = "//p[@data-test='search-result-count']")
	private WebElement searchResultCount;

	/** Shown after a search with no match. */
	@FindBy(xpath = "//div[@data-test='no-results']")
	private WebElement noResultsMessage;

	// ---------- Product cards ----------
	@FindBy(xpath = "//a[starts-with(@data-test,'product-')]")
	private List<WebElement> productCards;

	@FindBy(xpath = "//h5[@data-test='product-name']")
	private List<WebElement> productNames;

	@FindBy(xpath = "//span[@data-test='product-price']")
	private List<WebElement> productPrices;

	@FindBy(xpath = "//div[@data-test='co2-rating-badge']")
	private List<WebElement> co2RatingBadges;

	@FindBy(xpath = "//span[@data-test='out-of-stock']")
	private WebElement outOfStockLabel;

	@FindBy(xpath = "//button[@data-test='compare-btn']")
	private List<WebElement> compareBtns;

	// ---------- Pagination ----------
	@FindBy(xpath = "//button[@data-test='pagination-prev']")
	private WebElement previousPageBtn;

	@FindBy(xpath = "//ul[@class='pagination']//button[starts-with(@aria-label,'Page-')]")
	private List<WebElement> pageNumberBtns;

	@FindBy(xpath = "//button[@data-test='pagination-next']")
	private WebElement nextPageBtn;

	// ---------- Comparison bar (shown after clicking Compare on 2 products) ----------
	@FindBy(xpath = "//div[@data-test='comparison-bar']")
	private WebElement comparisonBar;

	@FindBy(xpath = "//button[@data-test='clear-comparison']")
	private WebElement clearComparisonBtn;

	@FindBy(xpath = "//a[@data-test='compare-link']")
	private WebElement compareNowLink;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public String getTitle() {
		return driver.getTitle();
	}

	// getter methods
	public WebElement getPageHeading() { return pageHeading; }
	public WebElement getSortDropdown() { return sortDropdown; }
	public WebElement getPriceMinSlider() { return priceMinSlider; }
	public WebElement getPriceMaxSlider() { return priceMaxSlider; }
	public WebElement getPriceMinValue() { return priceMinValue; }
	public WebElement getPriceMaxValue() { return priceMaxValue; }
	public List<WebElement> getCategoryCheckboxes() { return categoryCheckboxes; }
	public List<WebElement> getBrandCheckboxes() { return brandCheckboxes; }
	public WebElement getEcoFriendlyCheckbox() { return ecoFriendlyCheckbox; }
	public WebElement getSearchTextField() { return searchTextField; }
	public WebElement getSearchResetBtn() { return searchResetBtn; }
	public WebElement getSearchBtn() { return searchBtn; }
	public WebElement getSearchCaption() { return searchCaption; }
	public WebElement getSearchTerm() { return searchTerm; }
	public WebElement getSearchResultCount() { return searchResultCount; }
	public WebElement getNoResultsMessage() { return noResultsMessage; }
	public List<WebElement> getProductCards() { return productCards; }
	public List<WebElement> getProductNames() { return productNames; }
	public List<WebElement> getProductPrices() { return productPrices; }
	public List<WebElement> getCo2RatingBadges() { return co2RatingBadges; }
	public WebElement getOutOfStockLabel() { return outOfStockLabel; }
	public List<WebElement> getCompareBtns() { return compareBtns; }
	public WebElement getPreviousPageBtn() { return previousPageBtn; }
	public List<WebElement> getPageNumberBtns() { return pageNumberBtns; }
	public WebElement getNextPageBtn() { return nextPageBtn; }
	public WebElement getComparisonBar() { return comparisonBar; }
	public WebElement getClearComparisonBtn() { return clearComparisonBtn; }
	public WebElement getCompareNowLink() { return compareNowLink; }

	// ---------- Actions ----------
	public void searchProduct(String productName) {
		searchTextField.clear();
		searchTextField.sendKeys(productName);
		searchBtn.click();
	}

	public void resetSearch() {
		searchResetBtn.click();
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

	public void clickCompareNow() {
		compareNowLink.click();
	}

	public void clearComparison() {
		clearComparisonBtn.click();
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

}
