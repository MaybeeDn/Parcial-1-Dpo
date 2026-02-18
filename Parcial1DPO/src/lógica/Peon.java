package lógica;

public class Peon extends Piezas {
	
	public Peon(int posicionI,int posicionF, int PosibleMovimiento, int MovimientoFinal) {
		super(posicionI, posicionF,PosibleMovimiento,MovimientoFinal);
	}

	@Override
	public int Movimientos() {
		return getMovimientoFinal() - PosibleMovimiento;
	}

	@Override
	public int PosicionF() {
		return getPosicion();
		}
	}

