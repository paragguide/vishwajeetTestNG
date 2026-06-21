package testcases;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import PageObjects.AccountPage;
import PageObjects.ActionsEle;
import PageObjects.HomePage;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class TC_inorganic extends BaseClass {

    @Test
    void test_inorganic() throws InterruptedException, IOException {
        AccountPage ap = new AccountPage(driver);
        HomePage hp = new HomePage(driver);
        ActionsEle ae = new ActionsEle(driver);

        System.out.println(">>> Login Started");
        ae.enterText(ap.username, "TestSupervisor", mywait);
        ae.enterText(ap.password, "Test@123", mywait);
        ae.Buttonpress(ap.subBtn, mywait);

        Thread.sleep(3000);
        ae.handlePopupIfPresent(hp.forceLoginOkBtn, mywait);
        Thread.sleep(3000);
        ae.handlePopupIfPresent(hp.proceedYesBtn, mywait);

        // --- NAVIGATION ---
        driver.switchTo().defaultContent();
        System.out.println(">>> Opening Side Menu");
        ae.Buttonpress(hp.sideMen, mywait);
        Thread.sleep(1500);

        try {
            if(hp.navResetBtn.isDisplayed()) {
                ae.Buttonpress(hp.navResetBtn, mywait);
                Thread.sleep(2000);
                ae.Buttonpress(hp.sideMen, mywait);
            }
        } catch (Exception e) {}

        // --- SELECT INORGANIC ---
        System.out.println(">>> Selecting Inorganic_OB...");
        boolean menuSelected = false;

        try {
            if(hp.searTxt.size() > 0 && hp.searTxt.get(0).isDisplayed()) {
                WebElement sideSearch = hp.searTxt.get(0);
                sideSearch.click();
                sideSearch.clear();
                ae.enterText(sideSearch, "Inorganic", mywait);
                Thread.sleep(1000);
                sideSearch.sendKeys(Keys.ENTER);
                Thread.sleep(2000);
            }

            if(hp.inorgOpt.isDisplayed()) {
                ae.Buttonpress(hp.inorgOpt, mywait);
                menuSelected = true;
            }
        } catch (Exception e) {
            System.out.println("Side menu search failed.");
        }

        if(!menuSelected) {
            try {
                ae.Buttonpress(hp.processTreeExpand, mywait);
                Thread.sleep(1000);
                ae.Buttonpress(hp.inorgOpt, mywait);
            } catch (Exception e) {
                ((JavascriptExecutor)driver).executeScript("arguments[0].click();", hp.inorgOpt);
            }
        }

        // --- TABS ---
        System.out.println(">>> Force Clicking 'Manage' Tab...");
        try { ae.Buttonpress(hp.sideMen, mywait); Thread.sleep(1000); } catch(Exception e) {}

        boolean manageClicked = false;
        try { ae.Buttonpress(hp.manageMen, mywait); manageClicked = true; } catch(Exception e) {}
        if(!manageClicked) {
            try { hp.manageMenText.click(); manageClicked = true; } catch(Exception e) {}
        }
        if(!manageClicked) {
            ((JavascriptExecutor)driver).executeScript("arguments[0].click();", hp.manageMen);
        }

        Thread.sleep(2000);

        boolean leadClicked = false;
        try { ae.Buttonpress(hp.leadMana, mywait); leadClicked = true; } catch(Exception e) {}
        if(!leadClicked) {
            try { hp.leadManaText.click(); leadClicked = true; } catch(Exception e) {}
        }
        if(!leadClicked) {
            ((JavascriptExecutor)driver).executeScript("arguments[0].click();", hp.leadMana);
        }

        String arr[] = {"MNP-Fresh-Lead", "Common_NC", "Intern-NC", "React_common_pool", "positive_common"};

        String dataResultPath = System.getProperty("user.dir") + File.separator + "DataResult";
        new File(dataResultPath).mkdirs();
        FileOutputStream file_1 = new FileOutputStream(dataResultPath + File.separator + "Inorganic.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook();

        // --- MAIN DATA LOOP ---
        for (int i = 0; i < arr.length; i++) {
            System.out.println("\n>>> Processing: " + arr[i]); // going..

            driver.switchTo().defaultContent();
            ae.handlePopupIfPresent(hp.proceedYesBtn, mywait);

            // 1. SEARCH LOGIC (Using Index 1 Strategy)
            boolean searchSuccess = false;
            try {
                if (hp.searTxt.size() >= 2) {   // working
                   System.out.println(">>> Found search box at Index 1 (Default Content)");
                    WebElement searchInput = hp.searTxt.get(1);
                    searchInput.clear();
                    ae.enterText(searchInput, arr[i], mywait);

                    if(hp.searBtn.size() > 0) ae.Buttonpress(hp.searBtn.get(0), mywait);
                    else searchInput.sendKeys(Keys.ENTER);

                    searchSuccess = true;
                }
            } catch (Exception e) {
                System.out.println("Direct Index 1 access failed. Trying Frames...");
            }

            // 2. FRAME FALLBACK -- not going...
            if (!searchSuccess) {
            	
            	System.out.println("in if frame fall back...");
                boolean frameFound = false;
                long stopTime = System.currentTimeMillis() + 10000;
                while(System.currentTimeMillis() < stopTime && !frameFound) {
                    for (WebElement frame : hp.allIframes) {
                        driver.switchTo().frame(frame);
                        if (driver.findElements(By.xpath("//input[@placeholder='Search']")).size() > 0) {
                            System.out.println(">>> Found Frame with Search Box");
                            frameFound = true;
                            break;
                        }
                        driver.switchTo().defaultContent();
                    }
                    if(!frameFound) {
                        driver.switchTo().defaultContent();
                        Thread.sleep(1000);
                    }
                }

                if(frameFound) {
                    List<WebElement> inputs = driver.findElements(By.xpath("//input[@placeholder='Search']"));
                    if(inputs.size() > 0) {
                        WebElement searchInput = inputs.get(0);
                        JavascriptExecutor js = (JavascriptExecutor)driver;
                        js.executeScript("arguments[0].value = '';", searchInput);
                        ae.enterText(searchInput, arr[i], mywait);
                        searchInput.sendKeys(Keys.ENTER);
                        System.out.println(">>> Search Triggered (Inside Frame).");
                    }
                } else {
                    System.out.println("!!! Critical: Could not find search box anywhere.");
                    continue;
                }
            }
           
            Thread.sleep(5000);

            // 3. CLICK USER MAPPING LINK -- going to catch..
            try {
                // Find the link in the last column for the specific row
                WebElement mappingLink = hp.getUserMappingLink(arr[i]);
System.out.println(">>>>>>>>>>>>>"+mappingLink);

                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", mappingLink);
                Thread.sleep(1000);

                // Click it to open the popup
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", mappingLink);

                System.out.println(">>> Clicked User Mapping. Waiting for Modal...");
                Thread.sleep(3000);
            } catch (Exception e) {
            	e.printStackTrace();
                System.out.println("!!! User Mapping link not found for: " + arr[i]);
                workbook.createSheet(arr[i]).createRow(0).createCell(0).setCellValue("Lead Not Found");
                continue;
            }

           
            
            // 4. SCRAPE DATA FROM MODAL
            // Switch to default content as modals are usually top-level overlays
            driver.switchTo().defaultContent();
System.out.println("switch to default page...........>>>>");
            List<WebElement> modalRows = hp.assignedUserRows;
            int count = modalRows.size();
            System.out.println(">>> Modal Rows found: " + count);

            XSSFSheet sheet = workbook.createSheet(arr[i]);
            // Create Header
            XSSFRow headerRow = sheet.createRow(0);
            headerRow.createCell(0).setCellValue("User ID");
            headerRow.createCell(1).setCellValue("User Name");

            if (count == 0) {
                sheet.createRow(1).createCell(0).setCellValue("No Data in Modal");
            } else {
                for (int j = 0; j < count; j++) {
                    try {
                        XSSFRow excelRow = sheet.createRow(j + 1); // Start from row 1
                        WebElement webRow = modalRows.get(j);
                        List<WebElement> cells = webRow.findElements(By.tagName("td"));

                        // Based on Step 8 screenshot:
                        // Col 0 = Checkbox, Col 1 = User ID, Col 2 = User Name
                        if(cells.size() >= 3) {
                            String id = cells.get(1).getText();
                            String name = cells.get(2).getText();

                            excelRow.createCell(0).setCellValue(id);
                            excelRow.createCell(1).setCellValue(name);
                        }
                    } catch (Exception e) {
                        System.out.println("Error reading modal row " + j);
                    }
                }
            }

            // 5. CLOSE MODAL
            try {
                ae.Buttonpress(hp.modalCloseBtn, mywait);
                System.out.println(">>> Modal Closed.");
            } catch (Exception e) {
                // Fallback escape key
                new org.openqa.selenium.interactions.Actions(driver).sendKeys(Keys.ESCAPE).perform();
            }

            Thread.sleep(1000);
        }

        workbook.write(file_1);
        workbook.close();
        file_1.close();
        System.out.println(">>> Excel Saved Successfully.");
    }
}