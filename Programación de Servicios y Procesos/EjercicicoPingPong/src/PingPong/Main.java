package PingPong;

public class Main {

	public static void main(String[] args)throws InterruptedException {
		
		Mesa mesa = new Mesa();
		
		Jugador a = new Jugador(mesa,0,"A"); 
		Jugador b = new Jugador(mesa,1,"B"); 
		Jugador c = new Jugador(mesa,2,"C"); 
		
		a.start();
		b.start();
		c.start();
		a.join();
		b.join();
		c.join();
		
		System.out.println("Fin");

	}

}
