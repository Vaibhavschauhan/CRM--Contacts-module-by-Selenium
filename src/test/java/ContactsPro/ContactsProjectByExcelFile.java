package ContactsPro;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ContactsProjectByExcelFile {
public static void main(String[] args) throws IOException {
		
		FileInputStream fis2 = new FileInputStream("C:\\Users\\Dell\\OneDrive\\Desktop\\Selenium Wrokspace\\VtigerContacts\\src\\test\\resources\\ContactsProject.xlsx");
		Workbook wb = WorkbookFactory.create(fis2);
		
		String lastname = wb.getSheet("ConProSheet").getRow(3).getCell(0).getStringCellValue();
		String title = wb.getSheet("ConProSheet").getRow(3).getCell(1).getStringCellValue();
		
		
		FileInputStream fis1 = new FileInputStream("C:\\Users\\Dell\\OneDrive\\Desktop\\Selenium Wrokspace\\VtigerContacts\\src\\test\\resources\\Contacts.properties");
		Properties pObj1 = new Properties();
		pObj1.load(fis1);
		
		String USERNAME = pObj1.getProperty("un");
		String PASSWORD = pObj1.getProperty("pwd");
		String URL = pObj1.getProperty("url");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get(URL);
		
		WebElement un=driver.findElement(By.name("user_name"));
		un.sendKeys(USERNAME);
		WebElement pwd=driver.findElement(By.name("user_password"));
		pwd.sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		
		driver.findElement(By.linkText("Contacts")).click();
		
		driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();
		
		WebElement Lastname= driver.findElement(By.name("lastname"));
		Lastname.sendKeys(lastname);
		
		WebElement Title = driver.findElement(By.name("title"));
		Title.sendKeys(title);
		
		driver.findElement(By.name("button")).click();
		
		WebElement logoutimg = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		Actions act= new Actions(driver);
		act.moveToElement(logoutimg).build().perform();
		
		driver.findElement(By.linkText("Sign Out")).click();
		
		driver.quit();
	}

}
