package Tests;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import Base.TestBase;
import Page.MarketResultsPage;
import Utils.CsvWriterUtil;
import Utils.DataReader;

public class MarketResultsTest extends TestBase {
    private MarketResultsPage marketResultsPage;
    ExtentTest test;
    @BeforeMethod
    public void init() {
      
        marketResultsPage = new MarketResultsPage(page);
    }

    @Test
    public void scrapeAndWriteCSV() throws IOException {
    	test=extent.createTest("EPEX Spot Data Scrapper").assignAuthor("Ujjal").assignCategory("Functional");
    	DataReader dr=new DataReader();
        String url = dr.getUrl();
        marketResultsPage.navigateToPage(url);
        List<String[]> data = marketResultsPage.scrapeData();

        Path outputPath = Path.of("OutPutData", "market_results.csv");
        CsvWriterUtil.writeToCsv(data, outputPath);


//        List<String[]> data = marketResultsPage.scrapeData();
//
//        try (FileWriter writer = new FileWriter("OutPutData//market_results.csv")) {
//            writer.write("Low,High,Last,Weight Avg\n");
//            for (String[] row : data) {
//                writer.write(String.join(",", row) + "\n");
//            }
//        }
    }

    @AfterSuite
    public void cleanup() {
        tearDown();
    }
}
