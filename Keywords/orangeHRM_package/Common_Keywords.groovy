package orangeHRM_package

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class Common_Keywords {



	@Keyword
	def waitForElement(TestObject to, int timeout) {
		return WebUI.waitForElementVisible(to, timeout)
	}
	@Keyword
	def GenerateRandomName() {
		String randomName = "User_" + System.currentTimeMillis()
		return randomName
	}

	@Keyword
	def TakeScreenshotWithTimestamp() {
		String timestamp = new Date().format("yyyyMMdd_HHmmss")
		String folderpath= "C:\\Users\\Codeboard\\Katalon Studio\\Task_Exercise\\Screenshots"
		WebUI.takeScreenshot(folderpath+"screenshot_" + timestamp + ".png")
	}
}
