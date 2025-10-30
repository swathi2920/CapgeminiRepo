package Oct_14;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioDemo { 
     static WebDriver driver;
     void setup() {
    	 driver = new ChromeDriver();
    	 driver.get("https://www.ksrtc.in/");
    	 
     }
     void verifyOneway() {
    	 driver.findElement(By.xpath("//label/span[text()='One Way']")).click();
     }
     void verifyRoundtrip() {
    	 driver.findElement(By.xpath("//label/span[text()='Round Trip']")).click();
     }
     void Select_Arrival_City() {
    	 driver.findElement(By.xpath("//div/label[text()='Leaving From']")).click();
     }
     void VerifyBoth() {
    	 List<WebElement> wb = driver.findElements(By.xpath("//div[@class='mode--wrap']//label/span"));
    	 int cnt=wb.size();
    	 System.out.println("The number of elements are : "+cnt);
    	 for(int i=0;i<cnt;i++) {
    		 String str = wb.get(i).getText();
    		 System.out.println(str);
    		 wb.get(i).click();
    	 }
//    	 for(WebElement i : wb) {
////    		 String str = wb.get(i).getText();
//    		 System.out.println(i.getText());
//    		 i.click();
//    	 }
    	 
    	 for(WebElement i : wb) {
    		 System.out.println(i.isDisplayed());
    		 System.out.println(i.isEnabled());
    		 System.out.println(i.isSelected());
    	 }
     }
     public static void main(String[] args) {
    	 RadioDemo r  = new RadioDemo();
    	 r.setup();
    	 //r.verifyOneway();[
    	 r.verifyRoundtrip();
    	 //r.Select_Arrival_City();
    	 r.VerifyBoth();
     }
}
