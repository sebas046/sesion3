package pkg;


import java.util.ArrayList;
import java.util.List;

import pkg.Movimiento.Signo;


public class Cuenta{
	String numero;
	String titular;
	double saldo;
	private final List<Movimiento> mMovimientos;
	

	
	public Cuenta(String numero, String titular, double saldoInicial) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
        this.mMovimientos = new ArrayList<>();

	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public Double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	public void ingresar(double Cantidad) {
		saldo += Cantidad;

        Movimiento m = new Movimiento(Signo.H,
                "Ingresados " + Cantidad + "€ en la cuenta " + numero,
                Cantidad);

        mMovimientos.add(m);

		
		
	}
	public void retirar(double Cantidad) {
		double nuevoSaldo = saldo - Cantidad;

	    if (nuevoSaldo >= -500) {
	        saldo = nuevoSaldo;
	        Movimiento m = new Movimiento(Signo.D,
	                "Retirados " + Cantidad + "€ en la cuenta " + numero,
	                Cantidad);
	        mMovimientos.add(m);
	    } else {
	        System.out.println("Operación no permitida: saldo insuficiente en " 
	                           + titular + " para retirar " + Cantidad + "€");
	    }

		
		
		
	}
	


}
