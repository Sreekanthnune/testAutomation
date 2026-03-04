package pages;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import base.BasePage;

public class FormPage extends BasePage {

	public FormPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this); // ✅ CRITICAL: Initialize PageFactory
	}

	// ===== Text Input Fields =====
	@FindBy(xpath = "//input[@placeholder='Enter Name']")
	private WebElement txtName;

	@FindBy(xpath = "//input[@id='email']")
	private WebElement txtEmail;

	@FindBy(xpath = "//input[@id='phone']")
	private WebElement txtPhone;

	@FindBy(xpath = "//textarea[@id='textarea']")
	private WebElement txtAddress;

	// ===== Radio Buttons =====
	@FindBy(xpath = "//input[@class='form-check-input' and @value='male']")
	private WebElement rdoMale;

	@FindBy(xpath = "//input[@class='form-check-input' and @value='female']")
	private WebElement rdoFemale;

	// ===== Checkboxes =====
	@FindBy(xpath = "//input[@class='form-check-input' and @type='checkbox']")
	private List<WebElement> checkboxes;

	// ===== Dropdown =====
	@FindBy(id = "colors")
	private WebElement drpColors;

	// ===== Date Pickers =====
	@FindBy(id = "datepicker")
	private WebElement datePicker;

	@FindBy(xpath = "//input[@id='txtDate' and @name='SelectedDate']")
	private WebElement datePicker2;

	@FindBy(id = "start-date")
	private WebElement startDatePicker;

	@FindBy(id = "end-date")
	private WebElement endDatePicker;

	// ===== Submit Button =====
	@FindBy(xpath = "//button[contains(@class,'submit')]")
	private WebElement btnSubmit;

	@FindBy(xpath = "//div[@id='result']")
	private WebElement DatePicker3RangeResult;

	// ===== Methods to interact with the form elements =====

	/**
	 * Enter name in the form
	 */
	public void enterName(String name) {
		try {
			waitUtils.waitForVisibilityOfElement(txtName);
			txtName.clear();
			txtName.sendKeys(name);
			System.out.println("✅ Entered name: " + name);
		} catch (Exception e) {
			System.out.println("❌ Error entering name: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Enter email in the form
	 */
	public void enterEmail(String email) {
		try {
			waitUtils.waitForVisibilityOfElement(txtEmail);
			txtEmail.clear();
			txtEmail.sendKeys(email);
			System.out.println("✅ Entered email: " + email);
		} catch (Exception e) {
			System.out.println("❌ Error entering email: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Enter phone in the form
	 */
	public void enterPhone(String phone) {
		try {
			waitUtils.waitForVisibilityOfElement(txtPhone);
			txtPhone.clear();
			txtPhone.sendKeys(phone);
			System.out.println("✅ Entered phone: " + phone);
		} catch (Exception e) {
			System.out.println("❌ Error entering phone: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Enter address in the form
	 */
	public void enterAddress(String address) {
		try {
			waitUtils.waitForVisibilityOfElement(txtAddress);
			txtAddress.clear();
			txtAddress.sendKeys(address);
			System.out.println("✅ Entered address: " + address);
		} catch (Exception e) {
			System.out.println("❌ Error entering address: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Select gender radio button
	 */
	public void selectGender(String gender) {
		try {
			if (gender.equalsIgnoreCase("male")) {
				waitUtils.waitForElementToBeClickable(rdoMale);
				rdoMale.click();
				System.out.println("✅ Selected gender: Male");
			} else if (gender.equalsIgnoreCase("female")) {
				waitUtils.waitForElementToBeClickable(rdoFemale);
				rdoFemale.click();
				System.out.println("✅ Selected gender: Female");
			} else {
				System.out.println("❌ Invalid gender option: " + gender);
			}
		} catch (Exception e) {
			System.out.println("❌ Error selecting gender: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Select days from checkboxes
	 */
	public void selectDays(List<String> days) {
		try {
			if (checkboxes.isEmpty()) {
				System.out.println("❌ No checkboxes found for days selection");
				return;
			}
			List<String> lowerCaseDays = days.stream().map(String::toLowerCase).toList();
			for (WebElement checkbox : checkboxes) {
				String value = checkbox.getAttribute("value");
				if (value != null && lowerCaseDays.contains(value.toLowerCase())) {
					waitUtils.waitForElementToBeClickable(checkbox);
					if (!checkbox.isSelected()) {
						checkbox.click();
						System.out.println("✅ Selected: " + value);
					}
				} else {
					if (checkbox.isSelected()) {
						checkbox.click();
						System.out.println("✅ Deselected: " + value);
					}
				}
			}
		} catch (Exception e) {
			System.out.println("❌ Error selecting days: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Select color from dropdown
	 */
	public void selectColor(String color) {
		try {
			waitUtils.waitForVisibilityOfElement(drpColors);
			Select select = new Select(drpColors);
			select.selectByVisibleText(color);
			System.out.println("✅ Selected color: " + color);
		} catch (Exception e) {
			System.out.println("❌ Error selecting color: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Select date in first date picker
	 */
	public void selectDate(String date) {
		try {
			waitUtils.waitForVisibilityOfElement(datePicker);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].value='" + date + "';", datePicker);
			System.out.println("✅ Selected date 1: " + date);
		} catch (Exception e) {
			System.out.println("❌ Error selecting date 1: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Select date in second date picker
	 */
	public void selectDate2(String date) {
		try {
			waitUtils.waitForVisibilityOfElement(datePicker2);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].value='" + date + "';", datePicker2);
			System.out.println("✅ Selected date 2: " + date);
		} catch (Exception e) {
			System.out.println("❌ Error selecting date 2: " + e.getMessage());
			throw e;

		}
	}

	/**
	 * Select start date
	 */
	public void selectStartDate(String date) {
		try {
			waitUtils.waitForVisibilityOfElement(startDatePicker);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].value='" + date + "';", startDatePicker);
			System.out.println("✅ Selected start date: " + date);
		} catch (Exception e) {
			System.out.println("❌ Error selecting start date: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Select end date
	 */
	public void selectEndDate(String date) {
		try {
			waitUtils.waitForVisibilityOfElement(endDatePicker);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].value='" + date + "';", endDatePicker);
			System.out.println("✅ Selected end date: " + date);
		} catch (Exception e) {
			System.out.println("❌ Error selecting end date: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Submit the form
	 */
	public void clickSubmit() {
		try {
			waitUtils.waitForElementToBeClickable(btnSubmit);
			btnSubmit.click();
			System.out.println("✅ Form submitted");
		} catch (Exception e) {
			System.out.println("❌ Error submitting form: " + e.getMessage());
			throw e;
		}
	}

	public String getDatePicker3RangeResult() {
		try {
			waitUtils.waitForVisibilityOfElement(DatePicker3RangeResult);
			String resultText = DatePicker3RangeResult.getText();
			System.out.println("✅ Date Picker 3 Range Result: " + resultText);
			return resultText;
		} catch (Exception e) {
			System.out.println("❌ Error getting date picker 3 range result: " + e.getMessage());
			throw e;
		}
	}

	/**
	 * Fill entire form with all data
	 */
	public String fillForm(String name, String email, String phone, String address, String gender, List<String> days,
			String color, String date1, String date2, String startDate, String endDate,String expectedDatePicker3Result) {
		enterName(name);
		enterEmail(email);
		enterPhone(phone);
		enterAddress(address);
		selectGender(gender);
		selectDays(days);
		selectColor(color);
		selectDate(date1);
		selectDate2(date2);
		selectStartDate(startDate);
		selectEndDate(endDate);
		clickSubmit();
		return getDatePicker3RangeResult();
	}
}