package StrategyTemplateMethod;
/**
 * @author francisco.magarino
 *
 */
public interface MetodoPagoStrategy {
	void realizarPago();
	void solicitarDatos();
	void validarPago();
	void conectarPasarela();
	void aplicarPasarela();
	void emitirJustificante();
}
