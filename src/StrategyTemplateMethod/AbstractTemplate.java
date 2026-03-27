package StrategyTemplateMethod;

public abstract class AbstractTemplate implements MetodoPagoStrategy {
	
	public final void realizarPago() {
		solicitarDatos();
		validarPago();
		conectarPasarela();
		aplicarPasarela();
		emitirJustificante();
	}
}
