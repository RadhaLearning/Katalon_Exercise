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

 
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import groovy.json.JsonSlurper
 
// Send GET request
def response = WS.sendRequest(findTestObject('Object Repository/GET_User'))
 
// Validate Status Code
WS.verifyResponseStatusCode(response, 201)
 
// Parse JSON response
def json = new JsonSlurper().parseText(response.getResponseBodyContent())
 
// Basic validations
assert json.total > 0 : "Total products should be greater than 0"
assert json.limit > 0 : "Limit should be greater than 0"
assert json.products.size() > 0 : "Products list should not be empty"
 
// Validate each product contains required fields
json.products.each { product ->
	assert product.id != null         : "Product ID is missing"
	assert product.title != null      : "Product title is missing"
	assert product.price != null      : "Product price is missing"
	assert product.rating != null     : "Product rating is missing"
	assert product.stock != null      : "Product stock is missing"
}
 
// Validate first product fields specifically
def firstProduct = json.products[0]
println "First Product Title: ${firstProduct.title}"
 
assert firstProduct.title instanceof String
assert firstProduct.price instanceof Number
 
println "API Validation Successful"