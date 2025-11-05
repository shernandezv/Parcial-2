package excepciones;

public class DivisionPorCeroException extends Exception {
	public DivisionPorCeroException() {
		super("El parámetro a es 0 y no corresponde a una ecuación de segundo orden");
	}
}
