import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.navigateToUrl('https://opensource-demo.orangehrmlive.com/web/index.php/auth/login')

WebUI.click(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/button_Login'))

WebUI.verifyElementVisible(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/span_Required'))

WebUI.verifyElementText(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/span_Required'), 'Required')

WebUI.verifyElementVisible(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/span_Required_1'))

WebUI.verifyElementText(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/span_Required_1'), 'Required')

String username = CustomKeywords.'orangeHRM_package.Common_Keywords.GenerateRandomName'()

WebUI.setText(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/input_Username_username'), username)

WebUI.setEncryptedText(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/input_Password_password'), 'cvW8qx4B2o3F4VwP/kNsqA==')

WebUI.click(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/button_Login'))

WebUI.verifyElementVisible(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/p_Invalid credentials'))

WebUI.verifyElementText(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/p_Invalid credentials'), 'Invalid credentials')

WebUI.setText(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/input_Username_username'), 'Admin')

WebUI.setEncryptedText(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/input_Password_password'), 'hUKwJTbofgPU9eVlw/CnDQ==')

CustomKeywords.'orangeHRM_package.Common_Keywords.TakeScreenshotWithTimestamp'()

WebUI.click(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/button_Login'))

CustomKeywords.'orangeHRM_package.Common_Keywords.waitForElement'(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/h6_Dashboard'), 
    10)

WebUI.verifyElementVisible(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/h6_Dashboard'))

WebUI.verifyElementText(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/h6_Dashboard'), 'Dashboard')

WebUI.click(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/i_Upgrade_oxd-icon bi-caret-down-fill oxd-u_ca92f9'))

WebUI.verifyElementVisible(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/a_Logout'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/a_Logout'), 0)

WebUI.click(findTestObject('Object Repository/Login_Logout_Page_OrangeHRM/a_Logout'))

WebUI.closeBrowser()

