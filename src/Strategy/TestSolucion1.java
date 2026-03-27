package Strategy;
/**
 * @author francisco.magarino
 *
 */
public class TestSolucion1 {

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
