package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import pkg.Cuenta;

class testCuenta {
	
	private static Cuenta cuenta12345;
	private static Cuenta cuenta67890;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		cuenta12345= new Cuenta("12345","cuenta12345",50.0);
		cuenta67890= new Cuenta("67890","cuenta67890",0.0);
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	void setUp() throws Exception {
		cuenta12345 = new Cuenta("12345", "cuenta12345", 50.0);
        cuenta67890 = new Cuenta("67890", "cuenta67890", 0.0);

	
	}

	@AfterEach
	void tearDown() throws Exception {
		
	}
	@Test
	void testretirar1Cuenta12345() {
		cuenta12345.retirar(200.0);
		assertEquals(-150.0, cuenta12345.getSaldo());	
		
	}
	
	@Test
	void testretirar2Cuenta67890() {
		cuenta67890.retirar(350.0);
		assertEquals(-350.0, cuenta67890.getSaldo());	
		
	}
	
	@Test
	void testIngreso3cuenta12345() {
		cuenta12345.retirar(200.0);
		cuenta12345.ingresar(100.0);
		assertEquals(-50.0, cuenta12345.getSaldo());
		
	}
	
	@Test
	void testretirar4Cuenta67890() {
		cuenta67890.retirar(350.0);
		cuenta67890.retirar(200.0);
		assertEquals(-350.0, cuenta67890.getSaldo());
	}
	
	@Test
	void testretirar5Cuenta67890() {
		cuenta67890.retirar(350.0);
        cuenta67890.retirar(150.0);
		assertEquals(-500.0, cuenta67890.getSaldo());
		
	}
	
	@Test
	void testretirar6cuenta12345() {
		cuenta12345.retirar(200.0);
		cuenta12345.ingresar(100.0);
		cuenta12345.retirar(200.0);
		assertEquals(-250.0, cuenta12345.getSaldo());

	}
	
	@Test
	void testIngreso7cuenta67890() {
		cuenta67890.retirar(350.0);
        cuenta67890.retirar(150.0); 
        cuenta67890.ingresar(50.0);
		assertEquals(-450.0, cuenta67890.getSaldo());

		
	}
	@Test
	void testretirar8cuenta67890() {
		cuenta67890.retirar(350.0);
        cuenta67890.retirar(150.0); 
        cuenta67890.ingresar(50.0); 
        cuenta67890.retirar(100.0); 
        assertEquals(-450.0, cuenta67890.getSaldo());

		
	}
	


}
