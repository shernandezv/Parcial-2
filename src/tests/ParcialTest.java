package tests;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import excepciones.DivisionPorCeroException;
import excepciones.RaicesImaginariasException;
import logica.Parcial;


public class ParcialTest {
	private Parcial parcial =  new Parcial();
	
	@Test
	public void raicesTest() throws RaicesImaginariasException, DivisionPorCeroException {
		ArrayList<Double> lista1 = parcial.raices(1, 1, -2);
		assertEquals(1, lista1.get(0));
		assertEquals(-2, lista1.get(1));
		
		ArrayList<Double> lista2 = parcial.raices(1, -1, -2);
		assertEquals(2, lista2.get(0));
		assertEquals(-1, lista2.get(1));
		
		ArrayList<Double> lista3 = parcial.raices(1, -17, 16);
		assertEquals(16, lista3.get(0));
		assertEquals(1, lista3.get(1));
		
		assertThrows(DivisionPorCeroException.class, () -> {parcial.raices(0, 17, 16);});
		assertThrows(DivisionPorCeroException.class, () -> {parcial.raices(0, 1, 6);});
		assertThrows(DivisionPorCeroException.class, () -> {parcial.raices(0, 165, -65);});
		
		assertThrows(RaicesImaginariasException.class, () -> {parcial.raices(3, 3, 3);});
		assertThrows(RaicesImaginariasException.class, () -> {parcial.raices(3, 4, 3);});
		assertThrows(RaicesImaginariasException.class, () -> {parcial.raices(3, 5, 3);});
	}
	
}
