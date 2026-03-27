package StrategyTemplateMethod;
/**
 * @author francisco.magarino
 *
 */
public class TestSolucion2 {

	public static void main(String[] args) {
		GestorPago gestorPago = new GestorPago(new PagoConTarjetaBancariaStrategy());
        gestorPago.recibirPago();
        System.out.println();
        gestorPago.setMetodoPagoStrategy(new PagoPorTransferenciaStrategy());
        gestorPago.recibirPago();
        System.out.println();
        gestorPago.setMetodoPagoStrategy(new PagoPorBizumStrategy());
        gestorPago.recibirPago();
	}
	
}
