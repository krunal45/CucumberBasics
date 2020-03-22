package com.runnerFile;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;


@RunWith(Cucumber.class)
@CucumberOptions(
	    features= {"C:\\Users\\krunal\\git\\BCE-Automation\\CucumberBasics\\src\\main\\java\\Features\\TaggingExample01.feature"},// used to store path of Feature File
	    glue={"com.stepDefinition"},//Used to store path of step definition File
	    format= {"pretty","html:testOutput.html","json:jsonOutput/samplejson.json","junit:junit_xml/cucumber.xml"},
	    monochrome=true,
	    strict=false,
	    dryRun=true,
	    tags= {"~@RegressionTest","~@SmokeTest","~@EndToEndTest"} 
	    // Or  - > {"@SmokeTest,@RegressionTest"} tags having smoke or regression test will be executed
	    // And - > {"@SmokeTest","@RegressionTest"} tags having smoke and regression test will be executed
	    // not - > {"~@SmokeTest","@EndtoEndTest"} in this case 'smoke test' will not be executed
	)

public class MyRunner {
}
    

