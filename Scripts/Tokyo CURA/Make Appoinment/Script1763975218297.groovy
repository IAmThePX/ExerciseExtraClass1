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

// Variabel untuk login
String username = 'John Doe'

String password = 'ThisIsNotAPassword'

// Variabel untuk facility
String facility = 'Tokyo CURA Healthcare Center'

// Buka browser dan akses website
WebUI.openBrowser('')

WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/')

// Klik tombol Make Appointment
WebUI.click(findTestObject('Tokyo CURA/Make Appoinment/btn_make_appoinment'))

// Input username & password
WebUI.setText(findTestObject('Tokyo CURA/Make Appoinment/txt_username'), username)

WebUI.setText(findTestObject('Tokyo CURA/Make Appoinment/txt_password'), password)

// Klik login
WebUI.click(findTestObject('Tokyo CURA/Make Appoinment/btn_login'))

// Pilih facility berdasarkan variabel
WebUI.selectOptionByLabel(findTestObject('Tokyo CURA/Make Appoinment/select_facility'), facility, false)

// Kondisi if-else: jika facility Tokyo, centang apply hospital readmission
if (facility.equals('Tokyo CURA Healthcare Center')) {
    WebUI.click(findTestObject('Tokyo CURA/Make Appoinment/chk_hospital_readmission'))
} else {
    WebUI.comment('Facility bukan Tokyo, tidak perlu centang readmission')
}

// Pilih program (misalnya Medicare)
WebUI.click(findTestObject('Tokyo CURA/Make Appoinment/radio_program_medicare'))

// Isi tanggal appointment
WebUI.setText(findTestObject('Tokyo CURA/Make Appoinment/txt_visit_date'), '25/11/2025')

// Isi comment
WebUI.setText(findTestObject('Tokyo CURA/Make Appoinment/txt_comment'), 'Automation test appointment')

// Klik Book Appointment
WebUI.click(findTestObject('Tokyo CURA/Make Appoinment/btn_book_appoinment'))

// Verifikasi hasil
WebUI.verifyTextPresent('Appointment Confirmation', false)

// Tutup browser
WebUI.closeBrowser()

