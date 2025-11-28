
public class Autobus extends Transporte{

	private int numPlazas;
	private boolean tieneConductor;
	
	public Autobus(String marca, String modelo, int numRuedas,int numPlazas, boolean tieneConductor) {
		super(marca, modelo, numRuedas);
		this.numPlazas = numPlazas;
		this.tieneConductor = tieneConductor;
	}

	public int getNumPlazas() {
		return numPlazas;
	}

	public void setNumPlazas(int numPlazas) {
		this.numPlazas = numPlazas;
	}

	public boolean isTieneConductor() {
		return tieneConductor;
	}

	public void setTieneConductor(boolean tieneConductor) {
		this.tieneConductor = tieneConductor;
	}

	@Override
	public void iniciarVieje() {
		System.out.println("Iniciando viaje de mi autobus"+toString());
		
	}

	@Override
	public String toString() {
		return "Autobus [Marca="+ marca +", Modelo="+modelo+
				"numPlazas=" + numPlazas + ", tieneConductor=" + tieneConductor + "]";
	}
	
	
	
}
