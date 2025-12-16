package StepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import base.testbase;

public class Hooks {
    
    @Before
    public void setUp() {
        testbase.setUp();
    }
    
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            String screenshotPath = testbase.captureScreenshot(scenario.getName());
            System.out.println("Screenshot captured: " + screenshotPath);
        }
        testbase.tearDown();
    }
}
