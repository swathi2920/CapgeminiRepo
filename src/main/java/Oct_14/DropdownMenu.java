package Oct_14;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownMenu {
	static WebDriver driver;
     void setup() {
    	 driver = new ChromeDriver();
    	 driver.get("https://demo.guru99.com/test/newtours/");
    	 driver.manage().window().maximize();
     }
     void goto_flights() {
    	 driver.findElement(By.xpath("//tr/td/a[contains(text(),'Flights')]")).click();
     }
     void do_depart() throws InterruptedException{
    	 WebElement wb1 = driver.findElement(By.xpath("//tr/td/select[@name='fromPort']"));
    	 Select sl = new Select(wb1);
    	 
    	 sl.selectByIndex(2);
    	 Thread.sleep(100);
    	 sl.selectByValue("Paris");
    	 Thread.sleep(100);
    	 sl.selectByVisibleText("Acapulco");
    	 
    	 List<WebElement> ls = sl.getOptions();
    	 System.out.println(ls.size());
    	 
//    	 for(int i=0;i<ls.size();i++) {
//    		 System.out.println(ls.get(i).getText());
//    		 ls.get(i).click();
//    	 }
    	 
    	 for(int i=0;i<ls.size();i++) {
    		
    		 if(ls.get(i).getText().equals("Paris") ){
    			 ls.get(i).click();
    			 break;
    		 }
    	 }
    	 driver.close();
     }
     public static void main(String[] args) throws InterruptedException{
    	 DropdownMenu d = new DropdownMenu();
    	 d.setup();
    	 d.goto_flights();
    	 d.do_depart();
     }
}
