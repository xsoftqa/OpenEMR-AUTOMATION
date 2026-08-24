package com.openemr.utils;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import net.serenitybdd.core.Serenity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Hooks {
    
    private static final Logger logger = LoggerFactory.getLogger(Hooks.class);
    
    @Before
    public void setUp(Scenario scenario) {
        logger.info("Starting scenario: {}", scenario.getName());
        logger.info("Tags: {}", scenario.getSourceTagNames());
        
        // Set scenario information in Serenity session
        Serenity.recordReportData().withTitle("Scenario: " + scenario.getName());
    }
    
    @After
    public void tearDown(Scenario scenario) {
        logger.info("Finished scenario: {} - Status: {}", 
                   scenario.getName(), scenario.getStatus());
        
        if (scenario.isFailed()) {
            logger.error("Scenario failed: {}", scenario.getName());
            // Additional cleanup or reporting can be added here
        }
        
        // Serenity will handle browser cleanup automatically
        // based on serenity.restart.browser.for.each property
    }
}
