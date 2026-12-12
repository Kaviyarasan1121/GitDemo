import java.awt.RenderingHints.Key;
import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class Helloworld {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.ie.driver", "C:\\Users\\KAVIYARASAN D\\Downloads\\IEDriverServer_x64_4.0.0\\IEDriverServer.exe");
		WebDriver dr=new InternetExplorerDriver();
		
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\KAVIYARASAN D\\Downloads\\chromedriver_win32 (1)\\chromedriver.exe");
		//WebDriver dr=new ChromeDriver();
		
		//System.setProperty("webdriver.edge.driver", "C:\\Users\\KAVIYARASAN D\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		//WebDriver dr=new EdgeDriver();
		dr.get("http://www.google.com");
		dr.findElement(By.name("q")).sendKeys("selenium"+Keys.ENTER);
		
		System.err.println("user 2");
		System.err.println("user 2");
		System.err.println("user 2");

	}

}
