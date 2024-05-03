package com.storemanager.storemanager;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        plugin = {"pretty", "html:test-report/test-report.html"},
        features = {"src/test/resources"}
)
public class RunCucumberTest {
}
