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
        page.waitForSelector("table tbody tr:has(td:nth-child(4)):visible");

    }

    public List<String[]> scrapeData() {
        List<String[]> rows = new ArrayList<>();
     // Locator that selects only visible table rows which contain at least 4 <td> cells.
        // Ensures we capture real data rows (Low, High, Last, Weight Avg) and skip hidden rows.

        Locator tableRows = page.locator("table tbody tr:has(td:nth-child(4)):visible");


        int rowCount = tableRows.count();
        for (int i = 0; i < rowCount; i++) {
            Locator row = tableRows.nth(i);
         // First column: Low value

            String low = row.locator("td").nth(0).innerText().trim();
            // Second column: High value

            String high = row.locator("td").nth(1).innerText().trim();
         // Third column: Last  value

            String last = row.locator("td").nth(2).innerText().trim();
           // Fourth column: Weighted average value

            String weightAvg = row.locator("td").nth(3).innerText().trim();
            System.out.println(" Lows: " + low);
	        System.out.println(" Highs: " + high);
	        System.out.println(" Lasts: " + last);
	        System.out.println(" WeightAvgs: " + weightAvg);
            rows.add(new String[]{low, high, last, weightAvg});
        }

        return rows;
    }
}