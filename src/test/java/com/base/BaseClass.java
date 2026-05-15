package com.base;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * @author Logakarthick
 * @see purpose of this class is to store the basic functions as a method and to call the methods in requrid class after extendings this class
 * @since 13-05-2023
 */
public class BaseClass {
	public static WebDriver driver;

	/**
	 *  @author Logakarthick
	 *  @see this method is used to configure the browser based on String input
	 *  @param browsertype is passed as the parameter
	 *  @since 16-05-2023
	 */
	public static  void baseGetBrowser(String browserType) {
String v = System.getProperty("browser", "browserType");
		switch(v) {
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver= new ChromeDriver();
			break;	
		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			driver= new FirefoxDriver();
			break;
		case "ie":
			WebDriverManager.iedriver().setup();
			driver= new InternetExplorerDriver();
			break;
		case "edge":
			WebDriverManager.edgedriver().setup();
			driver= new EdgeDriver();
			break;
		
			default:
			break;
			
		}
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to wait until the element is visible before performing any action
	 *  @since 16-05-2023
	 */
	public static void baseVisibilityOfElement(WebElement element) {
		WebDriverWait driverWait= new WebDriverWait(driver,Duration.ofSeconds(30));
		driverWait.until(ExpectedConditions.visibilityOf(element));
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to wait for findElement and findElements
	 *  @since 16-05-2023
	 */
	public static void baseImplicitWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the project path
	 *  return this method return the path of project  in string
	 *  @since 13-05-2023
	 */
	public static String getProjectPath() {
		String path = System.getProperty("user.dir");
		return path;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the value from property file
	 *  @return this return the value of the key in string from property
	 *  @since 13-05-2023
	 */
	public static String getPropertyFileValue(String key) throws FileNotFoundException, IOException {
		Properties properties= new Properties();
//		File propertyFile = new File("C:\\Users\\saran\\Downloads\\OMRBranchHotelAutomation\\OMRBranchHotelAutomation\\Config\\Config.properties");
//		FileInputStream fin = new FileInputStream(propertyFile);
//		properties.load(fin);
		properties.load(new FileInputStream(getProjectPath()+"\\Config\\Config.properties"));
		Object obj= properties.get(key);
		String value=(String)obj;
		return value;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to maximize the browser
	 *  @since 13-05-2023
	 */
	public static void baseMaximizeBrowser() {
		driver.manage().window().maximize();
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to press the enter key
	 *  @since 13-05-2023
	 */
	public static void baseEnterKey() {
		try {
			Robot robot= new Robot();
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
		} catch (AWTException e) {
			e.printStackTrace();
		}
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to quit the browser
	 *  @since 13-05-2023
	 */
	public static void baseQuitBrowser() {
		driver.quit();
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to close the browser
	 *  @since 13-05-2023
	 */
	public static void baseCloseBrowser() {
		driver.close();
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to  take screenshote
	 *  @return this method returns byte array as b
	 *  @since 13-05-2023
	 */
	public byte[] screenShot() {
		TakesScreenshot screenShot= (TakesScreenshot)driver;
		byte[] b = screenShot.getScreenshotAs(OutputType.BYTES);
		return b;
	}
	/**
	 *  @author Logakarthick
	 *  @see this method is used to load the url to get method
	 *  @since 13-05-2023
	 */
	public static void baseLoadUrl(String url) {
		driver.get(url);
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to load the url to navigate method
	 *  @since 13-05-2023
	 */
	public static void baseNavigateToUrl(String url) {
		driver.navigate().to(url);
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to navigate back to previous page
	 *  @since 13-05-2023
	 */
	public static void baseNavigateBack() {
		driver.navigate().back();
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to refresh the current page
	 *  @since 13-05-2023
	 */
	public static void baseRefresh() {
		driver.navigate().refresh();
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to go to the forward page
	 *  @since 13-05-2023
	 */
	public static void baseNavigateForward() {
		driver.navigate().forward();
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to click the webelement
	 *  @since 13-05-2023
	 */
	public static void baseClickBtn(WebElement element) {
		baseVisibilityOfElement( element);
		element.click();
	}
	
	public static void baseJavacriptClickBtn(WebElement element) {
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", element);
		
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to clear the text in text box
	 *  @since 13-05-2023
	 */
	public static void baseClearTxt(WebElement element) {
		baseVisibilityOfElement( element);
		element.clear();
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to type the text in search box
	 *  @since 13-05-2023
	 */
	public  static void baseType(WebElement element,String value) {
		baseVisibilityOfElement( element);
		element.sendKeys(value);
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to clear and type in search box
	 *  @since 13-05-2023
	 */
	public static void baseClearAndType(WebElement element,String value) {
		baseVisibilityOfElement( element);
		element.clear();
		element.sendKeys(value);
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to find wheather the webelement is disabled or not
	 *  @since 13-05-2023
	 */
	public static boolean baseIsEleDisplayed(WebElement element) {
		baseVisibilityOfElement( element);
		return element.isDisplayed();
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to find wheather the webelement is enabled or not
	 *  @since 13-05-2023
	 */
	public static boolean baseIsEleEnabled(WebElement element) {
		baseVisibilityOfElement( element);
		return element.isEnabled();
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to find wheather the webelement is selected or not
	 *  @since 13-05-2023
	 */
	public static boolean baseIsEleSelected(WebElement element) {
		baseVisibilityOfElement( element);
		return element.isSelected();
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the current url
	 *  @since 13-05-2023
	 */
	public static String baseGetUrl() {
		return driver.getCurrentUrl();
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the text of the webelement
	 *  @since 13-05-2023
	 */
	public static String baseGetText(WebElement element) {
		baseVisibilityOfElement( element);
		return element.getText();	
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to pass the value in text box using javascript executor
	 *  @since 13-05-2023
	 */
	public void baseDateTypeUsingJavascript(WebElement element,String value) {
		baseVisibilityOfElement( element);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value',arguments[1])", element,value);
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the text of list of webelement
	 *  @return list of text of webelements
	 *  @since 13-05-2023
	 */
	public static List<String> baseGetListText(List<WebElement> element) {
		List <String> lists= new ArrayList<String>();
		driver.navigate().refresh();
		for (WebElement webElement : element) {
			String text = webElement.getText();
			lists.add(text);

		}
		return lists;	
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to get the title of current page
	 *  @since 13-05-2023
	 */
	public static String baseGetTitle() {
		return driver.getTitle();
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to switch between frame
	 *  @param webelement
	 *  @since 13-05-2023
	 */
	public static  void baseSwitchToFrame(WebElement element) {
		baseVisibilityOfElement( element);
		driver.switchTo().frame(element);	
	}
	
	/**
	 *  @author Logakarthick
	 *  @see this method is used to switch to default content
	 *  @since 13-05-2023
	 */
	public static  void baseSwitchToDefaultContent() {
		
		driver.switchTo().defaultContent();	
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to find element using id
	 *  @param webelement
	 *  @since 13-05-2023
	 */
	public static WebElement baseFindElementUsingId(String idValue) {
		WebElement findElement = driver.findElement(By.id(idValue));
		return findElement;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to find element using name value
	 *  @param webelement
	 *  @since 13-05-2023
	 */
	public static WebElement baseFindElementUsingName(String nameValue) {
		WebElement findElement = driver.findElement(By.name(nameValue));
		return findElement;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to find element using classname
	 *  @param webelement
	 *  @since 13-05-2023
	 */
	public static WebElement baseFindElementUsingClassName(String classNameValue) {
		WebElement findElement = driver.findElement(By.className(classNameValue));
		return findElement;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to find element using link text
	 *  @param webelement
	 *  @since 13-05-2023
	 */
	public static WebElement baseFindElementUsingLinkText(String linkText) {
		WebElement findElement = driver.findElement(By.linkText(linkText));
		return findElement;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to find element using partial link text
	 *  @param webelement
	 *  @since 13-05-2023
	 */
	public static WebElement baseFindElementUsingPartialLinkText(String partialLinkText) {
		WebElement findElement = driver.findElement(By.partialLinkText(partialLinkText));
		return findElement;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to find element using tegname
	 *  @param webelement
	 *  @since 13-05-2023
	 */
	public static WebElement baseFindElementUsingTagName(String tagNameValue) {
		WebElement findElement = driver.findElement(By.tagName(tagNameValue));
		return findElement;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to find element using xpath
	 *  @param webelement
	 *  @since 13-05-2023
	 */
	public static WebElement baseFindElementUsingXpath(String xpathValue) {
		WebElement findElement = driver.findElement(By.xpath(xpathValue));
		return findElement;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to find element using cssvalue
	 *  @param webelement
	 *  @since 13-05-2023
	 */
	public static WebElement baseFindElementUsingCssSelector(String cssValue) {
		WebElement findElement = driver.findElement(By.cssSelector(cssValue));
		return findElement;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to find list of elements using id
	 *  @param webelement
	 *  @since 13-05-2023
	 */
	public static List<WebElement> baseFindElementsUsingId(String idValue) {
		List<WebElement> findElements = driver.findElements(By.id(idValue));
		return findElements;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to find list of elements using name
	 *  @param webelement
	 *  @since 13-05-2023
	 */
	public static List<WebElement> baseFindElementsUsingName(String nameValue) {
		List<WebElement> findElements = driver.findElements(By.name(nameValue));
		return findElements;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to find list of elements using classname
	 *  @param webelement
	 *  @since 13-05-2023
	 */
	public static List<WebElement> baseFindElementsUsingClassName(String classNameValue) {
		List<WebElement> findElements = driver.findElements(By.className(classNameValue));
		return findElements;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to find list of elements using xpath
	 *  @param webelement
	 *  @since 13-05-2023
	 */
	public static List<WebElement> baseFindElementsUsingXpath(String xpathExpression) {
		List<WebElement> findElements = driver.findElements(By.xpath(xpathExpression));
		return findElements;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to find list of elements using css
	 *  @param webelement
	 *  @since 13-05-2023
	 */
	public static List<WebElement> baseFindElementsUsingCssSelector(String cssSelector) {
		List<WebElement> findElements = driver.findElements(By.cssSelector(cssSelector));
		return findElements;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to read the excel document
	 *  @param String location,String sheetName,int rowIndex
	 *  @throws IOException
	 *  @since 13-05-2023
	 */
	public static String baseExcelRead(String location,String sheetName,int rowIndex) throws IOException{
		String value = null;
		File file = new File(location);
		FileInputStream input = new FileInputStream(file);
		Workbook book = new XSSFWorkbook(input);
		Sheet sheet = book.getSheet(sheetName);
		int physicalNumberOfRows = sheet.getPhysicalNumberOfRows();
		System.out.println(physicalNumberOfRows);
		Row row = sheet.getRow(rowIndex);
		int physicalNumberOfCells = row.getPhysicalNumberOfCells();
		System.out.println(physicalNumberOfCells);

		for(int i=0;i<physicalNumberOfRows;i++) {
			Row row2 = sheet.getRow(i);
			for (int j = 0; j < physicalNumberOfCells; j++) {
				Cell cell = row2.getCell(j);
				int cellType = cell.getCellType();
				if(cellType==1) {
					value = cell.getStringCellValue();
					System.out.print(value);
				}else if(cellType==0) {
					if(DateUtil.isCellDateFormatted(cell)) {
						Date date = cell.getDateCellValue();
						SimpleDateFormat simple= new SimpleDateFormat("dd/MM/yyyy");
						String dateformat = simple.format(date);
						System.out.print(dateformat+" ");
					}else {
						double d = cell.getNumericCellValue();
						long l = (long)d;
						System.out.print(l);
					}
				}

			}
			System.out.println();
		}return value;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to take screenshot
	 *  @param String location
	 *  @throws IOException
	 *  @since 13-05-2023
	 */
	public static void baseTakeScreenShotBase(String location) throws IOException {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File f = new File(location);
		FileUtils.copyFile(source, f);
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to get attribute value
	 *  @param webelement String sendKeyValue
	 *  @return string of  attribute value
	 *  @since 13-05-2023
	 */
	public static String baseGetValue(WebElement element,String sendKeyValue ) {
		baseVisibilityOfElement( element);
		element.sendKeys(sendKeyValue);
		String typedValue = element.getAttribute("value");
		return typedValue;
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to drag the webelement
	 *  @param webelement source and destination
	 *  @since 13-05-2023
	 */
	public static void baseDragAndDrop(WebElement srcElement,WebElement dstElement) {
		baseVisibilityOfElement( srcElement);
		baseVisibilityOfElement( dstElement);
		WebElement source = srcElement;
		WebElement destination = dstElement;
		Actions action1 =new Actions(driver);
		action1.dragAndDrop(source, destination).perform();
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to scroll to the webelement using javascript
	 *  @param webelement 
	 *  @since 13-05-2023
	 */
	public static void baseScrollToElement(WebElement element) {
		baseVisibilityOfElement(element);
		WebElement scroll =element;
		JavascriptExecutor scrolling = (JavascriptExecutor)driver;
		scrolling.executeScript("arguments[0].scrollIntoView(false)", scroll);
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to accept the simple alert and get the alert text
	 *  @since 13-05-2023
	 */
	public static void baseSimpleAlert() {
		Alert alert= driver.switchTo().alert();
		String text = alert.getText();
		System.out.println("simple alert text: "+text);
		alert.accept();
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to dismiss the simple alert and get the alert text
	 *  @since 13-05-2023
	 */
	public static void baseDismissSimpleAlert() {
		Alert alert= driver.switchTo().alert();
		String text = alert.getText();
		System.out.println("simple alert text: "+text);
		alert.dismiss();
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to send the check string value in alert and accept the alert 
	 *  @param String alert value
	 *  @since 13-05-2023
	 */
	public static void basePromptAlert(String alertValue) {
		Alert alert= driver.switchTo().alert();
		String text = alert.getText();
		System.out.println("simple alert text: "+text);
		alert.sendKeys(alertValue);
		alert.accept();
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to send the check string value in alert and accept the alert 
	 *  @param String alert value
	 *  @since 13-05-2023
	 */
	public static void baseConfirmAlert(String alertValue,String confirmValue ) {
		Alert alert= driver.switchTo().alert();
		String text = alert.getText();
		System.out.println("simple alert text: "+text);
		if(text.contains(confirmValue)) {
			alert.accept();
		}else {
			alert.dismiss();
		}
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to update the excell 
	 *  @param String location,String sheetName,int rowIndex,int colIndex,String oldValue,String newValue
	 *  @throws IOException
	 *  @since 13-05-2023
	 */
	public static void baseExcelUpdate(String location,String sheetName,int rowIndex,int colIndex,String oldValue,String newValue ) throws IOException {
		File file = new File(location);
		FileInputStream input = new FileInputStream(file);
		Workbook book = new XSSFWorkbook(input);
		Sheet sheet = book.getSheet(sheetName);
		Cell cell = sheet.getRow(rowIndex).getCell(colIndex);
		String value = cell.getStringCellValue();

		if(value.contains(oldValue)) {
			cell.setCellValue(newValue);
		}
		FileOutputStream output = new FileOutputStream(file);
		book.write(output);
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to write on excell sheet
	 *  @param String location,String sheetName,int rowIndex,int colIndex,String Value
	 *  @throws IOException
	 *  @since 13-05-2023
	 */
	public static void baseExcelWrite(String location,String sheetName,int rowIndex,int colIndex,String Value ) throws IOException {
		File file = new File(location);
		FileInputStream input = new FileInputStream(file);
		Workbook book = new XSSFWorkbook(input);
		Sheet createdSheet = book.createSheet(sheetName);
		Row createdRow = createdSheet.createRow(rowIndex);
		Cell createdCell = createdRow.createCell(colIndex);
		createdCell.setCellValue(Value);
		FileOutputStream output= new FileOutputStream(file);
		book.write(output);
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to select in dropdown by index
	 *  @param Webelement element,String Value
	 *  @since 13-05-2023
	 */
	public static void baseSelectBoxIndex(WebElement element,int index) {
		baseVisibilityOfElement(element);
		Select s = new Select(element);
		s.selectByIndex(index);
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to select in dropdown by value
	 *  @param Webelement element,String Value
	 *  @since 13-05-2023
	 */
	public static void baseSelectBoxValue(WebElement element,String value) {
		baseVisibilityOfElement(element);
		Select s = new Select(element);
		s.selectByValue(value);
	}

	/**
	 *  @author Logakarthick
	 *  @see this method is used to select in dropdown by visible text
	 *  @param Webelement element,String Value
	 *  @since 13-05-2023
	 */
	public static void baseSelectBoxVisibleText(WebElement element,String visibleText) {
		baseVisibilityOfElement(element);
		Select s = new Select(element);
		s.selectByVisibleText(visibleText);
	}	
}
