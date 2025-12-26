package com.restful.booker.cucumber;

import com.restful.booker.testbase.TestBase;
import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/feature/",
        tags = "@sanity"
)
public class CucumberRunner extends TestBase {

}
