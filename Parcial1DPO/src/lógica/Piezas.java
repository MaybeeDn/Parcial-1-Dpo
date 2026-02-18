package lógica;

public abstract class Piezas {
	protected int posicionI, posicionF, PosibleMovimiento, MovimientoRealizado;
	
	public Piezas(int posicionI,int posicionF, int PosibleMovimiento,int MovimientoRealizado) {
		this.posicionI = posicionI;
		this.PosibleMovimiento = PosibleMovimiento;
		this.posicionF = posicionF;
		this.MovimientoRealizado = MovimientoRealizado;
		}
	
	public int getPosicion(){
		return posicionF;
		
	}
	
	public int getPosibleMovimiento() {
		return PosibleMovimiento;
	}
	
	public int getMovimientoFinal() {
		return MovimientoRealizado;
	}
	
	public void setPosicion(int posicion) {
		this.posicionI = posicionF - posicionI;
	}
	
	public void setPosibleMovimiento(int PosibleMovimiento) {
		this.PosibleMovimiento = PosibleMovimiento;
	}
		
	public abstract int Movimientos();
	public abstract int PosicionF();
	
}