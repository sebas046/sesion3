package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import pkg.calculadora;

class testcalculadora {

	@Test
    void testSuma() {
        assertEquals(5,calculadora.suma(2,3));
    }

    @Test
    void testResta() {
        assertEquals(1,calculadora.resta(4,3));
    }
    
    @Test
    void testMultiplica() {
        assertEquals(6,calculadora.multiplica(2,3));
    }
    
    @Test
    void testDivide() {
        assertEquals(2,calculadora.divide(6,3));
    }

	

}
