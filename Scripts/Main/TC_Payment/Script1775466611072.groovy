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

WebUI.callTestCase(findTestCase('Main/TC_Checkout'), [:])

WebUI.click(findTestObject('Object Repository/Page_Cart/button_Checkout'))

WebUI.setText(findTestObject('Object Repository/Page_Form/input_Checkout Your Information_first-name'), 'firstName')

WebUI.setText(findTestObject('Object Repository/Page_Form/input_Checkout Your Information_last-name'), 'lastName')

WebUI.setText(findTestObject('Object Repository/Page_Form/input_Checkout Your Information_postal-code'), '12345')

WebUI.click(findTestObject('Object Repository/Page_Form/input_Cancel_continue'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Payment/div_Sauce Labs Backpack'), GlobalVariable.G_Timeout)

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Payment/div_Sauce Labs Bike Light'), GlobalVariable.G_Timeout)

WebUI.click(findTestObject('Object Repository/Page_Payment/button_Finish'))

WebUI.verifyElementText(findTestObject('Object Repository/Page_Payment_Success/h2_Thank you for your order'), 'Thank you for your order!')

WebUI.takeScreenshot()

WebUI.callTestCase(findTestCase('Common/TC_Logout'), null)

