package utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {
	
	public void selectDragDropWithValue(WebElement element, String value) {
		Select object=new Select(element);
		object.selectByValue(value);
	}
	
	public void selectByIndexValue(WebElement element, int index) {
		Select object=new Select(element);
		object.selectByIndex(index);
	}
	
	public void selectByVisibleText(WebElement element, String text) {
		Select object=new Select(element);
		object.selectByVisibleText(text);
	}
	
	public void selectByJavaScriptExecutor(WebElement element, WebDriver driver) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", element);
	}
	
	public void selectByScrollUsingJavaScriptExecutor(WebDriver driver) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,350)", "");
	}
	
	
	
	
	
	
	
	
	
	/*4 methods
	selectby index
	select by visible text
	javascript executer
	javascript scroll*/

}
