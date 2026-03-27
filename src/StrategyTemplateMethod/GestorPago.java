package StrategyTemplateMethod;

public class GestorPago {
	private MetodoPagoStrategy metodoPagoStrategy;

	public GestorPago(MetodoPagoStrategy metodoPagoStrategy) {
		this.metodoPagoStrategy = metodoPagoStrategy;
	}

	private MetodoPagoStrategy getMetodoPagoStrategy() {
		return metodoPagoStrategy;
	}

	public void setMetodoPagoStrategy(MetodoPagoStrategy metodoPagoStrategy) {
		this.metodoPagoStrategy = metodoPagoStrategy;
	}
	
	public void recibirPago() {
		if (getMetodoPagoStrategy() == null)
				System.out.println("Aviso: No se ha seleccionado nigún método de pago");
		metodoPagoStrategy.realizarPago();
	}
	
}
