
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Autobus autobus = new Autobus("Mercedes", "AAAA", 8, 25, true);
		
		autobus.iniciarVieje();
		autobus.reservar();
		autobus.reparar();
		autobus.vender();
	}

}
