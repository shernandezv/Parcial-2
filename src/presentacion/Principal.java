package presentacion;

import java.util.ArrayList;

import excepciones.DivisionPorCeroException;
import excepciones.RaicesImaginariasException;
import logica.Parcial;

public class Principal {
	private Parcial parcial;
	public Principal() throws RaicesImaginariasException, DivisionPorCeroException {
		this.parcial = new Parcial()
;		ArrayList<Double> lista1 = parcial.raices(1, 1, -2);
		System.out.println(lista1.get(0));
		System.out.println(lista1.get(1));
		
		ArrayList<Double> lista2 = parcial.raices(1, -1, -2);
		System.out.println(lista2.get(0));
		System.out.println(lista2.get(1));
		
		ArrayList<Double> lista3 = parcial.raices(1, -17, 16);
		System.out.println(lista3.get(0));
		System.out.println(lista3.get(1));
	}
	public static void main(String[] args) throws RaicesImaginariasException, DivisionPorCeroException {
		new Principal();
	}
}
