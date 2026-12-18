package basics;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.softwaretesting.generic.BaseClass;
import com.softwaretesting.generic.ListenerImplementation;
import com.softwaretesting.pages.HomePage;

@Listeners(ListenerImplementation.class)
public class SampleTest extends BaseClass {

	@Test
	public void pageOpens() {
		String title = new HomePage(driver).getTitle();
		Assert.assertFalse(title.isEmpty(), "Page title is empty");
	}

}
