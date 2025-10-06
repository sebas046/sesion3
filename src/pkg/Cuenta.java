package pkg;

public class Cuenta{
	String numero;
	String titular;
	double saldo;
	
	public void Cuenta(double i) {
		saldo=i;
		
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

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	public void ingresar(double saldo) {
		saldo= 200.0;
	}
	public void retirar(double saldo) {
		saldo= -200.0;
	}
	


}
