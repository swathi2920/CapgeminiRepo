package Oct_14;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationDemo {
     static WebDriver driver;
     
     void setup() {
    	 driver = new ChromeDriver();
    	 driver.get("https://www.google.com/?zx=1760426802304&no_sw_cr=1");
     }
     void ss() {
    	 File f1 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
    	 File f2 = new File(".//src/main/java/Oct_14/screenshot.png");
    	 try {
			FileUtils.copyFile(f1, f2);
			Date d = new Date();
			DateFormat df = new SimpleDateFormat("yyyy-MM-dd hh-mm-ss");
			String time=df.format(d);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	 
    	 
     }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        NavigationDemo n = new NavigationDemo();
        n.setup();
        //WebElement search = driver.findElement(By.id("APjFqb"));
        //search.sendKeys("Janoo's Water Land Kakinada.",Keys.ENTER);
        n.ss();
        
	}

}
