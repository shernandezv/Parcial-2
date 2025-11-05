package logica;

import java.util.ArrayList;

import excepciones.DivisionPorCeroException;
import excepciones.RaicesImaginariasException;

public class Parcial {
	
	
	public ArrayList<Double> raices(double a, double b, double c) throws RaicesImaginariasException, DivisionPorCeroException {
		ArrayList<Double> lista;
		double discriminante = Math.pow(b, 2) - (4*a*c);
		if (a == 0) {
			throw new DivisionPorCeroException();
		}
		if (discriminante < 0) {
			throw new RaicesImaginariasException(a, b, c);
		}
		lista = new ArrayList<Double>();
		lista.add((-b + Math.pow(discriminante, 0.5))/(2*a));
		lista.add((-b - Math.pow(discriminante, 0.5))/(2*a));
		return lista;
	}
}
