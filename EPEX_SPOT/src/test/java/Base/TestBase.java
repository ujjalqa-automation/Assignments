package Base;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class TestBase {
	
	protected static Playwright playwright;
	  protected static Browser browser; 
    protected static BrowserContext context;
    protected static Page page;
    
    protected ExtentReports extent;
    protected ExtentSparkReporter spark;
    protected static String browserName;  
    @BeforeSuite
    public void startReport() {
    	extent=new ExtentReports();
    	spark=new ExtentSparkReporter("report.html");
    	extent.attachReporter(spark);
    }
    
    @Parameters("browser")
    @BeforeMethod
    public void setUp(String browserName) {
        playwright = Playwright.create();
        switch (browserName.toLowerCase()) {

        case "firefox":
            browser = playwright.firefox().launch(
                new BrowserType.LaunchOptions().setHeadless(false));
            break;
        case "webkit":
            browser = playwright.webkit().launch(
                new BrowserType.LaunchOptions().setHeadless(false));
            break;
        default: // chromium
            browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false));
    }

        context = browser.newContext();
        page = context.newPage();
    }
    
    @AfterMethod
    public void takeScreenshotOnFailure(ITestResult result) {
        if (ITestResult.FAILURE == result.getStatus()) {
            page.screenshot(new Page.ScreenshotOptions()
                    .setPath(Paths.get("Screenshots/" + result.getName() + ".png"))
                    .setFullPage(true));
        }
    }
    public void tearDown() {
    	extent.flush();
        context.close();
        browser.close();
        playwright.close();
    }
}



