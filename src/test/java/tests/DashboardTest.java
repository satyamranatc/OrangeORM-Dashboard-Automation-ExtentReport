package tests;

import base.BaseTest;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginHelper;
import utils.ExtentManager;

public class DashboardTest extends BaseTest {

    @Test
    public void VerifyDashboard() {
        ExtentTest test = ExtentManager.getReportInstance().createTest("Verify Dashboard Visibility");

        test.log(Status.INFO, "Launching application and performing login");
        LoginHelper.login(driver);
        test.log(Status.PASS, "Login performed successfully");

        DashboardPage dp = new DashboardPage(driver);
        test.log(Status.INFO, "Checking dashboard visibility");
        boolean isVisible = dp.isDashboardVisible();

        if (isVisible) {
            test.log(Status.PASS, "Dashboard is visible as expected");
        } else {
            test.log(Status.FAIL, "Dashboard is not visible");
        }

        Assert.assertTrue(isVisible, "Dashboard is not visible");
    }
}

