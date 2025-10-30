package Oct_14;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calendar {
	static WebDriver driver;
	void setup() {
		driver = new ChromeDriver();
		driver.get("https://www.ksrtc.in/");
		
	}
	void workwithdate() {
//		driver.findElement(By.xpath("//div/input[@id='departDate']")).click();
		List<WebElement> wb;
		wb = driver.findElements(By.xpath("//div[@id='ui-datepicker-div']/div/table/tbody/tr/td/a]"));
		int cnt=wb.size();
		for(int i=0;i<cnt;i++) {
			System.out.println(wb.get(i));
			System.out.println(wb.get(i).getText());
		}
		

		
	}

	public static void main(String[] args) {
		Calendar c = new Calendar();
		c.setup();
		c.workwithdate();
	}
}
