import annotations.*;

public class SampleTests {

    private Calculator calc;

    @BeforeAll
    public static void setupAll() {
        System.out.println("    [SampleTests] Setting up test suite...");
    }

    @AfterAll
    public static void teardownAll() {
        System.out.println("    [SampleTests] Tearing down test suite...");
    }

    @BeforeEach
    public void setup() {
        calc = new Calculator();
    }

    @AfterEach
    public void teardown() {
        calc = null;
    }

    @Test
    @DisplayName("Addition: 2 + 3 = 5")
    public void testAdd() {
        Assert.assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("Addition with negatives")
    public void testAddNegative() {
        Assert.assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("Subtraction: 10 - 4 = 6")
    public void testSubtract() {
        Assert.assertEquals(6, calc.subtract(10, 4));
    }

    @Test
    @DisplayName("Multiplication: 3 × 7 = 21")
    public void testMultiply() {
        Assert.assertEquals(21, calc.multiply(3, 7));
    }

    @Test
    @DisplayName("Multiply by zero")
    public void testMultiplyByZero() {
        Assert.assertEquals(0, calc.multiply(5, 0));
    }

    @Test
    @DisplayName("Division: 10 / 3 ≈ 3.33")
    public void testDivide() {
        Assert.assertEquals(3.333, calc.divide(10, 3), 0.01);
    }

    @Test
    @DisplayName("Division by zero throws ArithmeticException")
    public void testDivideByZero() {
        Assert.assertThrows(ArithmeticException.class, () -> calc.divide(1, 0));
    }

    @Test
    @DisplayName("Calculator is not null after setup")
    public void testNotNull() {
        Assert.assertNotNull(calc);
    }

    @Test
    @DisplayName("Intentional failure for demo")
    public void testIntentionalFailure() {
        Assert.assertEquals(100, calc.add(2, 3), "This test is designed to fail");
    }

    @Test
    @Disabled("Demonstrating disabled test")
    @DisplayName("Skipped test")
    public void testSkipped() {
        Assert.assertTrue(false);
    }

    @Test
    @Timeout(50)
    @DisplayName("Fast test within timeout")
    public void testWithinTimeout() {
        Assert.assertEquals(4, calc.add(2, 2));
    }

    @Test
    @DisplayName("Array equality check")
    public void testArrayEquals() {
        int[] expected = {1, 2, 3};
        int[] actual = {1, 2, 3};
        Assert.assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("assertNotEquals check")
    public void testNotEquals() {
        Assert.assertNotEquals(0, calc.add(1, 1));
    }

    @Test
    @DisplayName("assertFalse check")
    public void testFalse() {
        Assert.assertFalse(calc.add(1, 1) == 0);
    }

    @Test
    @DisplayName("assertNull check")
    public void testNull() {
        Object obj = null;
        Assert.assertNull(obj);
    }
}
