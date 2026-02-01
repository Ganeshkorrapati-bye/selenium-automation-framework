package tests;

import base.BaseTest;
import pages.LoginPage;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TestData;
import utils.Retry;
import org.testng.ITestResult;
import utils.ScreenshotUtil;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import utils.ExtentManager;

public class LoginTest extends BaseTest {
    ExtentReports extent = ExtentManager.getInstance();
    ExtentTest test;


    @BeforeMethod
    public void start() throws Exception {
        setup();
    }


    @Test(dataProvider = "loginData", dataProviderClass = TestData.class, retryAnalyzer = Retry.class)
    public void validLoginTest(String user, String pass){

        test = extent.createTest("Valid Login Test");

        LoginPage lp = new LoginPage(driver);
        lp.login(user, pass);

        test.pass("Login executed successfully");
    }



    @AfterMethod
    public void end(ITestResult result){

        if(ITestResult.FAILURE == result.getStatus()){
            test.fail("Test Failed");
            ScreenshotUtil.capture(getDriver(), result.getName());
        }

        extent.flush();
        tearDown();
    }





}
