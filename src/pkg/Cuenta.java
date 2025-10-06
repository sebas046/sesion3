package pkg;

public class Cuenta{
	String numero;
	String titular;
	double saldo;
	
	public Cuenta(double i) {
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

	public Double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	public void ingresar(double s) {
		saldo+=200;
		
	}
	public void retirar(double s) {
		saldo=-200;
		
	}
	


}
