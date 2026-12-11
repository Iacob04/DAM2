package PingPong;

public class Jugador extends Thread {
	
	private Mesa mesa;
	private String letra;
	private int id;
	
	public Jugador(Mesa mesa,int id, String letra) {
		
		this.mesa = mesa;
		this.letra = letra;
		this.id = id;
	}
	
	@Override
	public void run() {
		try {
			for(int i = 0; i<5; i++) {
				mesa.jugar(id, letra);
			}
		}catch(InterruptedException e) {
			return;
		}
	}

}
