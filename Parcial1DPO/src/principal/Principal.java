package principal;
import lógica.Alfil;
import lógica.Peon;
import lógica.Rey;
import lógica.Piezas;

public class Principal {
	public Principal(){
		Piezas p;
		p = new Peon(1, 3, 2, 1);
		System.out.println(p.Movimientos());
		System.out.println(p.PosicionF());
		
		p = new Alfil(1,4,4,4);
		System.out.println(p.Movimientos());
		System.out.println(p.PosicionF());
		
		p = new Rey(1,8,5,6);
		System.out.println(p.Movimientos());
		System.out.println(p.PosicionF());
		
		
				
		
	}
	
	public static void main(String[] args) {
		new Principal();
	}
	
	
}
