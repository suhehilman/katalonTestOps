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
import java.awt.Robot as Robot
import java.awt.event.KeyEvent as KeyEvent

WebUI.openBrowser(GlobalVariable.baseURL)

WebUI.takeScreenshot()

WebUI.setText(findTestObject('Object Repository/Page_Login/input_Swag Labs_user-name'), GlobalVariable.username)

WebUI.setText(findTestObject('Object Repository/Page_Login/input_Swag Labs_password'), GlobalVariable.password)

WebUI.click(findTestObject('Object Repository/Page_Login/input_Swag Labs_login-button'))

//Robot robot = new Robot()
//
//robot.keyPress(KeyEvent.VK_ESCAPE)
//
//robot.keyRelease(KeyEvent.VK_ESCAPE)
WebUI.verifyElementPresent(findTestObject('Object Repository/Page_Home/div_Swag Labs'), GlobalVariable.G_Timeout)

WebUI.takeScreenshot()

