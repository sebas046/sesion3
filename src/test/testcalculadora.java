package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class testcalculadora {

	@Test
	static void testSuma() {
		assertEquals(5, testcalculadora.suma(2, 3));
	}

	@Test
	static void testresta() throws Exception {
		assertEquals(1, testcalculadora.resta(4, 3));

	}

	@Test
	void testMultiplica() throws Exception {
		assertEquals(6, testcalculadora.multiplica(2, 3));

	}

	@Test
	void testDivisdir() throws Exception {
		assertEquals(2, testcalculadora.division(6, 3));

	}

	

}
