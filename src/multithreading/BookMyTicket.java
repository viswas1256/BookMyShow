package multithreading;
class BookMySeat{
	int totalTickets=10;
	synchronized void bookseat(int seatCount) {
		if(seatCount<=totalTickets) {
			System.out.println("tickets booked successfully");
			System.out.println("reamining tickets availability: "+ (totalTickets-seatCount));
			totalTickets=totalTickets-seatCount;
			System.out.println("reamining tickets availability: "+ totalTickets);

					
		}else {
			System.err.println("entered tickets were not available");
			System.err.println("remaining tickets you can book only :"+totalTickets);
		}
	}
}

public class BookMyTicket extends Thread {
	static BookMySeat bookMySeat;
	int seats;
	@Override
	public void run() {
		bookMySeat.bookseat(seats);
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		bookMySeat=new BookMySeat();
		
		BookMyTicket viswas=new BookMyTicket();
		viswas.seats=7;
		viswas.start();
		BookMyTicket jhon=new BookMyTicket();
		jhon.seats=5;
		jhon.start();
	}

}
