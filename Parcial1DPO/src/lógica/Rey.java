package lógica;

public class Rey extends Piezas {

	public Rey(int posicionI, int posicionF, int PosibleMovimiento, int MovimientoRealizado) {
		super(posicionI, posicionF, PosibleMovimiento, MovimientoRealizado);
	}

	@Override
	public int Movimientos() {
		return getMovimientoFinal();
	}

	@Override
	public int PosicionF() {
		return getPosicion();
	}
	
}