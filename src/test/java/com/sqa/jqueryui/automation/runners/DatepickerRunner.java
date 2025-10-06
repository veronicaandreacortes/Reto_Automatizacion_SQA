package com.sqa.jqueryui.automation.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/datepicker/datepicker.feature",
        glue = "com/sqa/jqueryui/automation/stepdefinitions",
        tags = "@3",
        snippets = CucumberOptions.SnippetType.CAMELCASE)
public class DatepickerRunner {
}
