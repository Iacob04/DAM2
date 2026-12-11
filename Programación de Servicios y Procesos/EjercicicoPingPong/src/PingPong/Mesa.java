package PingPong;

public class Mesa {
	
	private int turno = 0;
	
	public synchronized void jugar (int id, String letra)throws InterruptedException {
		while(turno != id) {
			wait();
		}
		System.out.println(letra);
		turno = (turno+1)%3;
		notifyAll();
	}
	

	/*private boolean turnoPing = true;
	
	
	public synchronized void ping() throws InterruptedException{
		
		while(!turnoPing) {
			wait();
		}
		System.out.println("PING");
		turnoPing = false;
		notifyAll();
		
	}
	
	public synchronized void pong() throws InterruptedException{
		
		while (turnoPing) {
			wait();
		}
		
		System.out.println("PONG");
		turnoPing = true;
		notifyAll();
		
	}
	*/
}
