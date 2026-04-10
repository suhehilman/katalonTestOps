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

WebUI.callTestCase(findTestCase('Common/TC_Login_Success'), [:])

WebUI.callTestCase(findTestCase('Common/Add_Product'), [('object_product') : findTestObject('Object Repository/Page_Home/button_Add to cart')])

WebUI.verifyElementText(findTestObject('Object Repository/Page_Home/a_Swag Labs_shopping_cart_link'), '1')

WebUI.callTestCase(findTestCase('Common/Add_Product'), [('object_product') : findTestObject('Object Repository/Page_Home/button_Add to cart_1')])

WebUI.verifyElementText(findTestObject('Object Repository/Page_Home/a_Swag Labs_shopping_cart_link'), '2')

backpack_price = WebUI.getText(findTestObject('Page_Home/price_sauceLabsBackpack_Home'))

bikeLight_price = WebUI.getText(findTestObject('Page_Home/price_sauceLabsBikeLight_Home'))

WebUI.click(findTestObject('Object Repository/Page_Home/a_Swag Labs_shopping_cart_link'))

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Cart/div_Sauce Labs Backpack'), GlobalVariable.G_Timeout)

WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Cart/div_Sauce Labs Bike Light'), GlobalVariable.G_Timeout)

WebUI.verifyElementText(findTestObject('Page_Cart/price_sauceLabBackpack_cart'), backpack_price)

WebUI.verifyElementText(findTestObject('Page_Cart/price_sauceLabBikeLight_cart'), bikeLight_price)

WebUI.takeScreenshot()

