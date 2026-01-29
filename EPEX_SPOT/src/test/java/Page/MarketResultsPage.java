package Page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import java.util.ArrayList;
import java.util.List;

public class MarketResultsPage {
    private final Page page;

    public MarketResultsPage(Page page) {
        this.page = page;
    }

    public void navigateToPage(String url) {
        page.navigate(url);
        page.waitForSelector("table tbody tr");
    }

    public List<String[]> scrapeData() {
        List<String[]> rows = new ArrayList<>();
        Locator tableRows = page.locator("table tbody tr");

        int rowCount = tableRows.count();
        for (int i = 0; i < rowCount; i++) {
            Locator row = tableRows.nth(i);
            String low = row.locator("td").nth(0).innerText();
            String high = row.locator("td").nth(1).innerText();
            String last = row.locator("td").nth(2).innerText();
            String weightAvg = row.locator("td").nth(3).innerText();
            System.out.println(" Lows: " + low);
	        System.out.println(" Highs: " + high);
	        System.out.println(" Lasts: " + last);
	        System.out.println(" WeightAvgs: " + weightAvg);
            rows.add(new String[]{low, high, last, weightAvg});
        }

        return rows;
    }
}