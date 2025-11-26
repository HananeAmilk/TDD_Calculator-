package org.testlogiciel;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.text.MessageFormat;
import java.time.Duration;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;
public class CalculatorTest {
    private Calculator calculator;
    private static Instant startedAt;
    @BeforeAll
    public static void initStartingTime(){
        System.out.println("Appel avant tous les tests");
        startedAt=Instant.now();
    }
    @AfterAll
    public static void showTestDuration(){
        System.out.println("Appel apres tous les tests");
        Instant endedAt = Instant.now();
        long duration= Duration.between(startedAt,endedAt).toMillis();
        System.out.println(MessageFormat.format("Durée des tests : {0} ms", duration));
    }
    @BeforeEach
    public void init() {
        calculator = new Calculator();
        System.out.println("methode executée avant chaque test");
    }

    @AfterEach
    public void undefCalculator(){
        System.out.println("Appel apres chaque test");
        calculator=null;
    }
    @Test
    public void add_shouldReturnSum_ofTwoPositiveNumbers(){
    //Arrange
        int a=2;
        int b=3;

        //Act
        int somme = calculator.add(a, b);
        //Assert
        assertEquals(5,somme);
    }
    @Test
    public void substract_shouldReturnDifference_ofTwoPositiveNumbers(){
        //Arrange
        int a=30;
        int b=3;

        //Act
        int differnece = calculator.substract(a, b);
        //Assert
        assertEquals(27,differnece);
    }
    @Test
    public void multiply_test(){
        //Arrange
        int a=3;
        int b=3;

        //Act
        int multiplication = calculator.multiply(a, b);
        //Assert
        assertEquals(9,multiplication);
    }
    @Test
    public void divide_test(){
        //Arrange
        int a=3;
        int b=3;

        //Act
        int division = calculator.divide(a, b);
        //Assert
        assertEquals(1,division);
    }

    //methode Power
    @Test
    void testPowerNormal() {

        assertThat(calculator.power(2, 3)).isEqualTo(8);
    }

    @Test
    void testPowerExponentZero() {
        Calculator calc = new Calculator();
        assertThat(calc.power(5, 0)).isEqualTo(1);
    }

    @Test
    void testPowerBaseZero() {
        Calculator calc = new Calculator();
        assertThat(calc.power(0, 5)).isEqualTo(0);
    }

    //methode iEven
    @Test
    void testEvenTrue() {
        assertThat(calculator.isEven(4)).isEqualTo(true);
    }
    @Test
    void testEvenFalse() {
        assertThat(calculator.isEven(7)).isEqualTo(false);
    }
    @Test
    void testEvenZero() {
        assertThat(calculator.isEven(0)).isEqualTo(true);
    }
    @Test
    void testEvenNegativeTrue() {
        assertThat(calculator.isEven(-2)).isEqualTo(true);
    }
    //methode absoluteValue
    @Test
    void testAbsoluteValuePositive() {
        assertThat(calculator.absoluteValue(5)).isEqualTo(5);
    }

    @Test
    void testAbsoluteValueNegative() {
        assertThat(calculator.absoluteValue(-3)).isEqualTo(3);
    }

    @Test
    void testAbsoluteValueZero() {

        assertThat(calculator.absoluteValue(0)).isEqualTo(0);
    }

    @ParameterizedTest(name="{0} + {1} doit etre egale à {2}")
    @CsvSource({"1,3,4","100,90,190","1000,2000,3000"})
    public void add_shouldReturnSum_ofMultipleIntegeres(int arg1, int arg2, int expectResult){
       // Arrange - Tout est pret
       //act -- Multiplier par Zero
        int actualResult = calculator.add(arg1, arg2);
       //Assert -- ça veut toujours 0
        assertThat(actualResult).isEqualTo(expectResult);
    }

    //methode modulo
    @Test
    void testModuloNormal() {
        assertThat(calculator.modulo(10, 3)).isEqualTo(1);
    }

    @Test
    void testModuloNegative() {
        assertThat(calculator.modulo(-7, 3)).isEqualTo(-7 % 3);
    }

    @Test
    void testModuloZeroDivisor() {
        assertThatThrownBy(() -> calculator.modulo(5, 0))
                .isInstanceOf(ArithmeticException.class);
    }
}
