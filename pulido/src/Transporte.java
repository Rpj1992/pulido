
public abstract class Transporte implements Reservable{

	protected String marca;
	protected String modelo;
	protected int numRuedas;
	
	public Transporte(String marca, String modelo, int numRuedas) {
		this.marca = marca;
		this.modelo = modelo;
		this.numRuedas = numRuedas;
	}
	
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public int getNumRuedas() {
		return numRuedas;
	}
	public void setNumRuedas(int numRuedas) {
		this.numRuedas = numRuedas;
	}
	
	public abstract void iniciarVieje();
	
}
