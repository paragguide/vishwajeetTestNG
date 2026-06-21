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

public class TC_organic extends BaseClass {

    @Test
    void test_organic() throws InterruptedException, IOException {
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

        // --- CAMPAIGN SELECTION ---
        System.out.println(">>> Selecting Organic_OB...");
        boolean menuSelected = false;

        try {
            // Try typing in the FIRST search box (Index 0 is usually side menu)
            if(hp.searTxt.size() > 0 && hp.searTxt.get(0).isDisplayed()) {
                WebElement sideSearch = hp.searTxt.get(0);
                sideSearch.click();
                sideSearch.clear();
                ae.enterText(sideSearch, "organic", mywait);
                Thread.sleep(1000);
                sideSearch.sendKeys(Keys.ENTER);
                Thread.sleep(2000);
            }

            if(hp.orgOpt.isDisplayed()) {
                ae.Buttonpress(hp.orgOpt, mywait);
                menuSelected = true;
            }
        } catch (Exception e) {
            System.out.println("Side menu search failed.");
        }

        if(!menuSelected) {
            try {
                ae.Buttonpress(hp.processTreeExpand, mywait);
                Thread.sleep(1000);
                ae.Buttonpress(hp.orgOpt, mywait);
            } catch (Exception e) {
                ((JavascriptExecutor)driver).executeScript("arguments[0].click();", hp.orgOpt);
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

        String arr[] = {"Organic_Fresh", "Organic_NC", "MNP_MBA", "Organic_React", "Organic_Posit"};

        String dataResultPath = System.getProperty("user.dir") + File.separator + "DataResult";
        new File(dataResultPath).mkdirs();
        FileOutputStream file_1 = new FileOutputStream(dataResultPath + File.separator + "organic.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook();

        // --- MAIN DATA LOOP ---
        for (int i = 0; i < arr.length; i++) {
            System.out.println("\n>>> Processing: " + arr[i]);

            driver.switchTo().defaultContent();
            ae.handlePopupIfPresent(hp.proceedYesBtn, mywait);

            // *** LOGIC FROM YOUR OLD FILE: Try Index 1 first ***
            boolean searchSuccess = false;
            try {
                // Check if we can find 2 search boxes in default content
                if (hp.searTxt.size() >= 2) {
                    System.out.println(">>> Found search box at Index 1 (Default Content)");
                    WebElement searchInput = hp.searTxt.get(1);
                    searchInput.clear();
                    ae.enterText(searchInput, arr[i], mywait);
                    ae.Buttonpress(hp.searBtn.get(0), mywait); // Assuming button index 0 corresponds
                    searchSuccess = true;
                }
            } catch (Exception e) {
                System.out.println("Direct Index 1 access failed. Trying Frames...");
            }

            // If direct access failed, use Frame Hunter
            if (!searchSuccess) {
                boolean frameFound = false;
                long stopTime = System.currentTimeMillis() + 10000;
                while(System.currentTimeMillis() < stopTime && !frameFound) {
                    for (WebElement frame : hp.allIframes) {
                        driver.switchTo().frame(frame);
                        // Check for Search Box inside frame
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
                    // Inside frame, usually there is only 1 search box visible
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

            // Link Click
            try {
                WebElement mappingLink = hp.getUserMappingLink(arr[i]);
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", mappingLink);
                Thread.sleep(1000);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", mappingLink);

                System.out.println(">>> Clicked User Mapping.");
                Thread.sleep(3000);
            } catch (Exception e) {
                System.out.println("!!! Link not found for: " + arr[i]);
                workbook.createSheet(arr[i]).createRow(0).createCell(0).setCellValue("Lead Not Found");
                continue;
            }

            // Scrape
            driver.switchTo().defaultContent();
            List<WebElement> modalRows = hp.assignedUserRows;
            int count = modalRows.size();
            System.out.println(">>> Modal Rows found: " + count);

            XSSFSheet sheet = workbook.createSheet(arr[i]);
            XSSFRow header = sheet.createRow(0);
            header.createCell(0).setCellValue("User ID");
            header.createCell(1).setCellValue("User Name");

            if (count == 0) {
                sheet.createRow(1).createCell(0).setCellValue("No Data in Modal");
            } else {
                for (int j = 0; j < count; j++) {
                    try {
                        XSSFRow excelRow = sheet.createRow(j + 1);
                        WebElement webRow = modalRows.get(j);
                        List<WebElement> cells = webRow.findElements(By.tagName("td"));
                        if(cells.size() >= 3) {
                            String id = cells.get(1).getText();
                            String name = cells.get(2).getText();
                            excelRow.createCell(0).setCellValue(id);
                            excelRow.createCell(1).setCellValue(name);
                        }
                    } catch (Exception e) {}
                }
            }

            try {
                ae.Buttonpress(hp.modalCloseBtn, mywait);
                System.out.println(">>> Modal Closed.");
            } catch (Exception e) {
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