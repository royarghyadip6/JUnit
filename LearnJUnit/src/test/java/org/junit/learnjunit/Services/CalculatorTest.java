package org.junit.learnjunit.Services;

import org.junit.After;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.AfterClass;
import org.junit.Test;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit test class for the Calculator service using JUnit 4.
 *
 * This test class demonstrates core JUnit 4 features and lifecycle management:
 * <ul>
 *   <li><strong>@Before annotation:</strong> Marks a method to be executed before each test method.
 *       Used for test setup and initialization. Runs before EVERY test method.</li>
 *   <li><strong>@After annotation:</strong> Marks a method to be executed after each test method.
 *       Used for cleanup and resource deallocation. Runs after EVERY test method.</li>
 *   <li><strong>@Test annotation:</strong> Marks a method as a test case. JUnit will discover and execute
 *       all methods marked with @Test. Each test method should be independent and test a single functionality.</li>
 *   <li><strong>assertEquals():</strong> JUnit assertion method that verifies expected and actual values match.</li>
 * </ul>
 *
 * <p><strong>Complete Test Lifecycle Flow (JUnit 4):</strong></p>
 * <pre>
 * CLASS LOADING:
 *   1. setUpClass() is called ONCE (due to @BeforeClass) - static method
 *
 * FOR EACH test method:
 *   2. setUp() is called (due to @Before)
 *   3. The test method executes
 *   4. tearDown() is called (due to @After)
 *
 * AFTER ALL TESTS:
 *   5. tearDownClass() is called ONCE (due to @AfterClass) - static method
 * </pre>
 *
 * <p><strong>Key Annotations Comparison:</strong></p>
 * <table border="1">
 *   <tr>
 *     <th>Annotation</th><th>Execution Count</th><th>Type</th><th>Use Case</th>
 *   </tr>
 *   <tr>
 *     <td>@BeforeClass</td><td>Once (before all tests)</td><td>static</td><td>Expensive setup: DB connections, file I/O</td>
 *   </tr>
 *   <tr>
 *     <td>@Before</td><td>Before each test</td><td>instance</td><td>Test-specific setup: create objects, reset state</td>
 *   </tr>
 *   <tr>
 *     <td>@After</td><td>After each test</td><td>instance</td><td>Test cleanup: reset state, clear resources</td>
 *   </tr>
 *   <tr>
 *     <td>@AfterClass</td><td>Once (after all tests)</td><td>static</td><td>Expensive cleanup: close DB, release resources</td>
 *   </tr>
 * </table>
 *
 * This class tests arithmetic operations of the Calculator class including addition, subtraction,
 * multiplication, and division. Each test validates that the Calculator performs its operations correctly
 * and returns the expected results.
 *
 * @author Test Developer
 * @version 1.0
 * @see Calculator
 * @see org.junit.Before
 * @see org.junit.After
 * @see org.junit.Test
 */
public class CalculatorTest {

    /**
     * Timestamp capturing the start time of the current test execution.
     * Used in conjunction with tearDown() to calculate test execution duration.
     */
    LocalDateTime dateTime;

    /**
     * Date object capturing the setup time of the current test.
     * Logged to console for debugging and verification purposes.
     */
    Date date;

    /**
     * JUnit 4 Class-Level Setup Method - Initializes shared resources ONCE before all tests.
     *
     * <p><strong>JUnit 4 @BeforeClass Annotation:</strong></p>
     * The @BeforeClass annotation indicates this method should be executed ONCE before any test methods
     * in the class run. This method must be static. It is useful for:
     * <ul>
     *   <li>Expensive operations that should only run once (database connection, file opening)</li>
     *   <li>Initializing shared test data used by all test methods</li>
     *   <li>Starting application servers or test containers</li>
     *   <li>Loading configuration or properties files</li>
     *   <li>Creating static resources that are reused across all tests</li>
     * </ul>
     *
     * <p><strong>Important Requirements:</strong></p>
     * <ul>
     *   <li>MUST be declared as <strong>static</strong> method</li>
     *   <li>Runs ONLY ONCE before all test methods in the class</li>
     *   <li>No instance variables available (because it's static)</li>
     *   <li>Paired with @AfterClass for cleanup of shared resources</li>
     * </ul>
     *
     * <p><strong>Execution Frequency:</strong> Runs ONCE before ALL @Test methods</p>
     *
     * <p><strong>Difference from @Before:</strong></p>
     * <pre>
     * @BeforeClass: Runs 1 time total (saves resources, useful for expensive setup)
     * @Before:      Runs N times (once per test method)
     * </pre>
     *
     * <p><strong>In this example:</strong></p>
     * This setUpClass method demonstrates class-level initialization by printing
     * a startup message showing test class initialization. In real scenarios, you would
     * establish database connections, initialize application context, etc.
     *
     * @see AfterClass
     */
    @BeforeClass
    public static void setUpClass() {
        System.out.println("========== CalculatorTest Suite Started ==========");
        System.out.println("Initializing shared resources for all Calculator tests");
        System.out.println("This runs ONCE before all test methods");
        System.out.println("================================================");
    }

    /**
     * JUnit 4 Class-Level Teardown Method - Cleans up shared resources AFTER all tests complete.
     *
     * <p><strong>JUnit 4 @AfterClass Annotation:</strong></p>
     * The @AfterClass annotation indicates this method should be executed ONCE after all test methods
     * in the class have completed. This method must be static. It is useful for:
     * <ul>
     *   <li>Closing database connections established in @BeforeClass</li>
     *   <li>Stopping application servers or test containers</li>
     *   <li>Releasing expensive shared resources</li>
     *   <li>Logging final test suite statistics</li>
     *   <li>Cleaning up temporary files or directories</li>
     * </ul>
     *
     * <p><strong>Important Requirements:</strong></p>
     * <ul>
     *   <li>MUST be declared as <strong>static</strong> method</li>
     *   <li>Runs ONLY ONCE after all test methods complete</li>
     *   <li>Runs even if tests fail or throw exceptions</li>
     *   <li>No instance variables available (because it's static)</li>
     *   <li>Paired with @BeforeClass for matching resource management</li>
     * </ul>
     *
     * <p><strong>Execution Frequency:</strong> Runs ONCE after ALL @Test methods complete</p>
     *
     * <p><strong>Difference from @After:</strong></p>
     * <pre>
     * @AfterClass: Runs 1 time total (cleanup expensive resources)
     * @After:      Runs N times (once per test method)
     * </pre>
     *
     * <p><strong>In this example:</strong></p>
     * This tearDownClass method demonstrates class-level cleanup by printing
     * a completion message showing test suite completion. In real scenarios, you would
     * close database connections, shutdown servers, and release resources established in @BeforeClass.
     *
     * @see BeforeClass
     */
    @AfterClass
    public static void tearDownClass() {
        System.out.println("================================================");
        System.out.println("========== CalculatorTest Suite Completed ==========");
        System.out.println("Releasing shared resources and cleaning up");
        System.out.println("This runs ONCE after all test methods");
        System.out.println("====================================================");
    }

    /**
     * JUnit 4 Setup Method - Initializes test fixtures before each test execution.
     *
     * <p><strong>JUnit 4 @Before Annotation:</strong></p>
     * The @Before annotation indicates this method should be executed once BEFORE each test method.
     * This is useful for:
     * <ul>
     *   <li>Initializing test objects and resources</li>
     *   <li>Setting up test data</li>
     *   <li>Establishing database connections or mock objects</li>
     *   <li>Resetting state between tests to ensure test independence</li>
     * </ul>
     *
     * <p><strong>Execution Frequency:</strong> Runs before EVERY individual @Test method</p>
     *
     * <p><strong>In this implementation:</strong></p>
     * This setUp method initializes timing variables (dateTime and date) that track when the test began.
     * These are used by the tearDown() method to measure and log test execution duration.
     * The setup time is printed to console for reference.
     *
     * @see After
     */
    @Before
    public void setUp() {
        dateTime = LocalDateTime.now();
        date = new Date();
        System.out.println("setUp start time: " + date);
    }

    /**
     * JUnit 4 Teardown Method - Cleans up resources after each test execution.
     *
     * <p><strong>JUnit 4 @After Annotation:</strong></p>
     * The @After annotation indicates this method should be executed once AFTER each test method completes.
     * This is useful for:
     * <ul>
     *   <li>Releasing test resources and cleaning up allocated memory</li>
     *   <li>Closing database connections or file handles</li>
     *   <li>Resetting static state or shared test data</li>
     *   <li>Logging test results or performance metrics</li>
     * </ul>
     *
     * <p><strong>Execution Frequency:</strong> Runs after EVERY individual @Test method (even if it fails)</p>
     *
     * <p><strong>Guarantee:</strong> @After methods are guaranteed to run even if the test throws an exception,
     * making them ideal for cleanup operations.</p>
     *
     * <p><strong>In this implementation:</strong></p>
     * This tearDown method calculates the elapsed time between test start (in setUp) and completion.
     * It logs the operation duration using Java 8's Duration and LocalDateTime APIs.
     * This helps identify slow-running tests.
     *
     * @see Before
     */
    @After
    public void tearDown() {
        System.out.println("Operation Time: " + Duration.between(dateTime, LocalDateTime.now()));
    }

    /**
     * Test Method: Addition Operation Verification
     *
     * <p><strong>JUnit 4 @Test Annotation:</strong></p>
     * The @Test annotation marks this method as a test case. JUnit framework automatically:
     * <ul>
     *   <li>Discovers methods annotated with @Test via reflection</li>
     *   <li>Executes each @Test method independently</li>
     *   <li>Runs setup (@Before) before this method</li>
     *   <li>Runs teardown (@After) after this method</li>
     *   <li>Reports pass/fail based on assertion results</li>
     * </ul>
     *
     * <p><strong>Test Execution Order:</strong> By default, JUnit 4 does NOT guarantee execution order.
     * Test methods should be independent and not rely on execution sequence.</p>
     *
     * <p><strong>Test Case Purpose:</strong></p>
     * Tests the Calculator.add(int a, int b) method by verifying that 1 + 2 = 3.
     *
     * <p><strong>Assertion Used:</strong></p>
     * assertEquals(expected, actual) - Verifies the actual result matches the expected value.
     * If the assertion fails, the test fails and JUnit reports it.
     *
     * <p><strong>Test Structure:</strong></p>
     * <pre>
     * Arrange: Create a Calculator instance
     * Act:     Call the add method with test values
     * Assert:  Verify the result using assertEquals
     * </pre>
     */
    @Test
    public void add() {
        System.out.println("Testing add method");
        Calculator calculator = new Calculator();
        int result = calculator.add(1, 2);
        assertEquals(3, result);
    }

    /**
     * Test Method: Subtraction Operation Verification
     *
     * <p><strong>JUnit 4 @Test Annotation:</strong></p>
     * Marks this as an independent test method that will be automatically discovered and executed by JUnit.
     * See {@link #add()} for detailed @Test annotation documentation.
     *
     * <p><strong>Test Case Purpose:</strong></p>
     * Tests the Calculator.sub(int a, int b) method by verifying that 1 - 2 = -1.
     * This validates that the subtraction method correctly handles negative results.
     *
     * <p><strong>Assertion Used:</strong></p>
     * assertEquals(expected, actual) - Confirms the subtraction produces the expected value of -1.
     *
     * <p><strong>Test Structure:</strong></p>
     * <pre>
     * Arrange: Create a Calculator instance
     * Act:     Call the sub method with test values (1, 2)
     * Assert:  Verify the result equals -1
     * </pre>
     *
     * @see #add()
     */
    @Test
    public void sub() {
        System.out.println("Testing sub method");
        Calculator calculator = new Calculator();
        int result = calculator.sub(1, 2);
        assertEquals(-1, result);
    }

    /**
     * Test Method: Multiplication Operation Verification
     *
     * <p><strong>JUnit 4 @Test Annotation:</strong></p>
     * Marks this as an independent test method. JUnit will execute this after setUp() and before tearDown().
     * See {@link #add()} for detailed @Test annotation documentation.
     *
     * <p><strong>Test Case Purpose:</strong></p>
     * Tests the Calculator.mul(int a, int b) method by verifying that 1 * 2 = 2.
     * This validates basic multiplication functionality.
     *
     * <p><strong>Assertion Used:</strong></p>
     * assertEquals(expected, actual) - Confirms the multiplication produces the expected value of 2.
     *
     * <p><strong>Test Structure:</strong></p>
     * <pre>
     * Arrange: Create a Calculator instance
     * Act:     Call the mul method with test values (1, 2)
     * Assert:  Verify the result equals 2
     * </pre>
     *
     * @see #add()
     */
    @Test
    public void mul() {
        System.out.println("Testing mul method");
        Calculator calculator = new Calculator();
        int result = calculator.mul(1, 2);
        assertEquals(2, result);
    }

    /**
     * Test Method: Division Operation Verification
     *
     * <p><strong>JUnit 4 @Test Annotation:</strong></p>
     * Marks this as an independent test method. JUnit automatically discovers and executes it.
     * See {@link #add()} for detailed @Test annotation documentation.
     *
     * <p><strong>Test Case Purpose:</strong></p>
     * Tests the Calculator.div(int a, int b) method by verifying that 10 / 2 = 5.0.
     * This validates division functionality with floating-point results.
     *
     * <p><strong>Assertion Used:</strong></p>
     * assertEquals(expected, actual, delta) - JUnit's three-parameter assertion for floating-point comparison.
     * The delta parameter (0.001f) specifies the acceptable tolerance for floating-point comparison.
     * This accounts for precision loss in floating-point arithmetic and ensures reliable test results.
     *
     * <p><strong>Why Delta is Needed for Floating-Point:</strong></p>
     * Floating-point numbers cannot be compared using direct equality (==) due to representation precision issues.
     * For example: 0.1 + 0.2 may not exactly equal 0.3 due to binary representation limitations.
     * Using delta ensures tests pass when results are "close enough" within the specified tolerance.
     *
     * <p><strong>Test Structure:</strong></p>
     * <pre>
     * Arrange: Create a Calculator instance
     * Act:     Call the div method with test values (10, 2)
     * Assert:  Verify the result equals 5.0 within ±0.001 tolerance
     * </pre>
     *
     * <p><strong>JUnit 4 Assertion Variants for Floating-Point:</strong></p>
     * <ul>
     *   <li>assertEquals(expected, actual, delta) - Allows tolerance specification</li>
     *   <li>assertTrue() / assertFalse() - For boolean conditions</li>
     *   <li>assertNull() / assertNotNull() - For null checks</li>
     *   <li>assertSame() / assertNotSame() - For object reference equality</li>
     * </ul>
     *
     * @see #add()
     */
    @Test
    public void div() {
        System.out.println("Testing div method");
        Calculator calculator = new Calculator();
        float result = calculator.div(10, 2);
        assertEquals(5.0f, result, 0.001f);
    }
}