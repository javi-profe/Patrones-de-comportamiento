package Strategy;

public class PagoPorTransferenciaStrategy implements MetodoPagoStrategy {

	@Override
	public void solicitarDatos() {
        System.out.println(PagoPorTransferenciaStrategy.class.getSimpleName() + " Solicitando datos de operación con tarjeta bancaria");		
	}

	@Override
	public void validarPago() {
        System.out.println(PagoPorTransferenciaStrategy.class.getSimpleName() + " Aplicada validación de pago");
	}

	@Override
	public void conectarPasarela() {
		System.out.println(PagoPorTransferenciaStrategy.class.getSimpleName() + " Conectando con pasarela de pago");
	}

	@Override
	public void aplicarPasarela() {
        System.out.println(PagoPorTransferenciaStrategy.class.getSimpleName() + " Aplicada pasarela de pago");
	}

	@Override
	public void emitirJustificante() {
        System.out.println(PagoPorTransferenciaStrategy.class.getSimpleName() + " Emitido justificante de pago");
	}

	@Override
	public void realizarPago() {
		solicitarDatos();
		validarPago();
		conectarPasarela();
		aplicarPasarela();
		emitirJustificante();
	}
	
}
