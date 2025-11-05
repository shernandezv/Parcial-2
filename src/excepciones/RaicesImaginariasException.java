package excepciones;

public class RaicesImaginariasException extends Exception {

	public RaicesImaginariasException(double a, double b, double c) {
		super("La ecuación con parámetros: a:"+ a +" b:"+ b+ " c:" + c +" tiene raices imaginarias");
	}
}
