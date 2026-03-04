package tests;

import java.util.List;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.FormPage;

public class FormTests extends BaseTest {

	@Test(priority = 1, description = "Test form submission with male data")
	public void testFormSubmission() {
		FormPage formPage = new FormPage(driver);
		formPage.enterName("Sreekanth");
		formPage.enterEmail("hwmvywekmjladdfoak@nespf.com");
		formPage.enterPhone("1234567890");
		formPage.enterAddress("123 Main St, Anytown, USA");
		formPage.selectGender("Male");
		formPage.selectDays(List.of("Monday", "Wednesday", "Friday"));
		formPage.selectColor("Red");
		formPage.selectDate("02/20/2026");
		formPage.selectDate2("2024-06-20");
		formPage.selectStartDate("2024-06-01");
		formPage.selectEndDate("2024-06-30");
		formPage.clickSubmit();

	}

	@Test(priority = 2, description = "Test form submission with Female data")
	public void testFormSubmissionWithFemaleData() {
		FormPage formPage = new FormPage(driver);
		formPage.enterName("Harini");
		formPage.enterEmail("hwmvywekmjlddfoak@nespf.com");
		formPage.enterPhone("0987654321");
		formPage.enterAddress("456 Elm St, Othertown, USA");
		formPage.selectGender("Female");
		formPage.selectDays(List.of("Tuesday", "Thursday"));
		formPage.selectColor("Blue");
		formPage.selectDate("10/07/2024");
		formPage.selectDate2("2024-07-15");
		formPage.selectStartDate("2024-07-01");
		formPage.selectEndDate("2024-07-31");
		formPage.clickSubmit();
	}
}
