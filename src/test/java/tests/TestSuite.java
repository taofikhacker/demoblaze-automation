package tests;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

/**
 * Test Suite to run all automation tests
 *
 * To run this suite:
 * mvn test -Dtest=TestSuite
 *
 * To run with specific browser:
 * mvn test -Dtest=TestSuite -Dbrowser=chrome
 * mvn test -Dtest=TestSuite -Dbrowser=firefox
 * mvn test -Dtest=TestSuite -Dbrowser=edge
 *
 * To run in headless mode:
 * mvn test -Dtest=TestSuite -Dheadless=true
 */
@Suite
@SuiteDisplayName("DemoBlaze E-Commerce Automation Test Suite")
@SelectClasses({
        LoginTest.class,
        SignUpTest.class,
        ProductTest.class,
        CartTest.class,
        E2ETest.class
})
public class TestSuite {
    // This class remains empty
    // It is used only as a holder for the above annotations
}