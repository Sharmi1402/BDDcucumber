package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import stepdefinitions.LoginSteps;

public class Hooks {

    @Before
    public void beforeScenario() {

        System.out.println("===== Scenario Started =====");
    }

    @After
    public void afterScenario() {

        if (LoginSteps.driver != null) {
            LoginSteps.driver.quit();
        }

        System.out.println("===== Scenario Ended =====");
    }
}