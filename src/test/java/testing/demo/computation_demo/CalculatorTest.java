package testing.demo.computation_demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

public class CalculatorTest {
	
	
	private static Calculator calculator;
	private static int tallyCount = 0;
	private static final String USER = "cma";
	
	//invocations
	
	@BeforeAll
	static void beforeAll() {
		System.out.printf("[Before All] Calculator Tests starting. Made by: %s\n", USER);
	}
	
	@BeforeEach
	void beforeEach(TestInfo testInfo) {
		calculator = new Calculator();
		tallyCount++;
		System.out.printf("\n[Before Each] Test #%d starting: %s", tallyCount, testInfo.getDisplayName());
	}
	
	static Stream<Arguments> addData(){
		return Stream.of(
		Arguments.of(100, 2, 102),
		Arguments.of(100, -2, 98),
		Arguments.of(-100, 2, -98),
		Arguments.of(-100, -2, -102)
		);
	}
	@ParameterizedTest(name = "{0} + {1} = {2}")
	@DisplayName("Add two numbers")
	@MethodSource("addData")
	public void addTwoNumbers(int a, int b, int expected){
		int result = calculator.add(a, b);
		
		assertEquals(expected, result);
	}
	
	@ParameterizedTest(name = "{0} - {1} = {2}")
	@DisplayName("Subtract two numbers")
	@CsvSource({
		"100, 2, 98",
		"100, -2, 102",
		"-100, 2, -102",
		"-100, -2, -98"
		
	})
	public void subtractTwoNumbers(int a, int b, int expected) {
		int result = calculator.substract(a, b);
		
		assertEquals(expected, result);
	}
	
	@ParameterizedTest(name = "{0} * {1} = {2}")
	@DisplayName("Multiply two numbers")
	@CsvFileSource(resources = "/data/mulitply.csv")
	public void multiplyTwoNumbers(int a, int b, int expected) {
		int result = calculator.multiple(a, b);
		
		assertEquals(expected, result);
	}
	@Test
	public void divideByZero() {
		assertThrows(IllegalArgumentException.class, () -> calculator.divide(10, 0));
	}
	
	@ParameterizedTest(name = "{0} / {1} = {2}")
	@DisplayName("Divide two numbers")
	@CsvSource({
		"100, 10, 10",
		"100, -2, -50",
		"2, 2, 1",
		"0, 10, 0"
		
	})
	
	public void divideByNums(int a, int b, int expected) {
		int result = calculator.divide(a, b);
		
		assertEquals(expected, result);
	}
	
	
	
	@AfterEach
	void afterEach(TestInfo testInfo) {
		System.out.printf("\n[After Each] Test #%d completed: %s\n", tallyCount, testInfo.getDisplayName());
	}
	@AfterAll
	static void afterAll() {
		System.out.printf("\n[After All] %d Calculator Tests complete. Made by: %s", tallyCount, USER);
	}
}
