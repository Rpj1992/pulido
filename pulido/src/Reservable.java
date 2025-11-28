
public interface Reservable {
	
	default void reservar() {
		System.out.println("Reservando transporte desde la interfaz PULIDO");
	}
}
