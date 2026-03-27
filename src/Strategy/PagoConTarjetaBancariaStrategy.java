package Strategy;

/**
 * @author francisco.magarino
 *
 */
public class PagoConTarjetaBancariaStrategy implements MetodoPagoStrategy {

	@Override
	public void solicitarDatos() {
        System.out.println(PagoConTarjetaBancariaStrategy.class.getSimpleName() + " Solicitando datos de operación con tarjeta bancaria");		
	}

	@Override
	public void validarPago() {
        System.out.println(PagoConTarjetaBancariaStrategy.class.getSimpleName() + " Aplicada validación de pago");
	}

	@Override
	public void conectarPasarela() {
		System.out.println(PagoConTarjetaBancariaStrategy.class.getSimpleName() + " Conectando con pasarela de pago");
	}

	@Override
	public void aplicarPasarela() {
        System.out.println(PagoConTarjetaBancariaStrategy.class.getSimpleName() + " Aplicada pasarela de pago");
	}

	@Override
	public void emitirJustificante() {
        System.out.println(PagoConTarjetaBancariaStrategy.class.getSimpleName() + " Emitido justificante de pago");
	}

	@Override
	public void realizarPago() {
		conectarPasarela();
		aplicarPasarela();
		solicitarDatos();
		validarPago();
		emitirJustificante();
	}

}
