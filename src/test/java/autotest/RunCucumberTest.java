package autotest;

import io.cucumber.junit.platform.engine.Constants;
import org.junit.platform.suite.api.*;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("autotest")
@ConfigurationParameter(
        key = Constants.GLUE_PROPERTY_NAME,
        value = "autotest.steps, autotest"  // ← Добавили autotest для CucumberSpringConfiguration
)
@ConfigurationParameter(
        key = Constants.PLUGIN_PROPERTY_NAME,
        value = "pretty"
)
public class RunCucumberTest {
}